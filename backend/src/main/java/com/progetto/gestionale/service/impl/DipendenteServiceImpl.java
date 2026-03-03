package com.progetto.gestionale.service.impl;

/**
 * ============================================================================
 * FILE: DipendenteServiceImpl.java
 * ============================================================================
 * Implementazione concreta del service per i Dipendenti.
 * Contiene la logica di business effettiva per le operazioni sui dipendenti.
 * 
 * Pattern utilizzati:
 * - Service Layer Pattern: separa la logica di business dal controller
 * - Dependency Injection: il repository viene iniettato da Spring
 * - Transaction Management: ogni metodo pubblico è transazionale
 * 
 * Annotations Spring utilizzate:
 * - @Service: dichiara la classe come bean di servizio
 * - @Transactional: gestisce le transazioni del database
 * 
 * @author Industriatech
 * @version 1.0
 */

import com.progetto.gestionale.entity.Dipendente;
import com.progetto.gestionale.repository.DipendenteRepository;
import com.progetto.gestionale.service.DipendenteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * @Service - Indica a Spring che questa classe è un bean di tipo Service
 * 
 * Spring Boot scannerà automaticamente questa classe durante l'avvio
 * e la registrerà come bean nel contesto dell'applicazione.
 * 
 * Il controller potrà iniettare questo service tramite @Autowired
 * o constructor injection.
 */
@Service

/**
 * Classe DipendenteServiceImpl
 * 
 * Implementa tutti i metodi definiti nell'interfaccia DipendenteService.
 * Ogni metodo è contrassegnato da @Transactional per garantire
 * l'integrità delle operazioni sul database.
 */
public class DipendenteServiceImpl implements DipendenteService {

    /**
     * dipendenteRepository - Repository per l'accesso ai dati
     * 
     * Il repository è un'interfaccia che estende JpaRepository.
     * Spring Data JPA crea automaticamente l'implementazione a runtime.
     * 
     * Final: il riferimento non può essere modificato dopo l'inizializzazione.
     * Questo è un best practice per la dependency injection.
     */
    private final DipendenteRepository dipendenteRepository;

    /**
     * Costruttore con dependency injection
     * 
     * @param dipendenteRepository Repository iniettato da Spring
     * 
     * Spring crea automaticamente l'oggetto DipendenteRepository
     * e lo passa a questo costruttore quando istanzia il service.
     * 
     * Constructor Injection è preferibile a @Autowired sul campo perché:
     * - Rende le dipendenze esplicite
     * - Facilita il testing (posso passare un mock)
     * - Previene NullPointerException
     */
    public DipendenteServiceImpl(DipendenteRepository dipendenteRepository) {
        this.dipendenteRepository = dipendenteRepository;
    }

    /**
     * {@inheritDoc}
     * 
     * @Transactional - Esegue il metodo in una transazione
     * 
     * Se il metodo completa senza eccezioni:
     * - Tutte le operazioni sul database vengono confermate (commit)
     * 
     * Se il metodo lancia un'eccezione:
     * - Tutte le operazioni vengono annullate (rollback)
     * 
     * Questo garantisce l'integrità dei dati: o tutte le operazioni
     * vanno a buon fine, o nessuna viene applicata.
     */
    @Transactional
    @Override
    public Dipendente creaDipendente(Dipendente dipendente) {
        /**
         * Regola di business: unicità dell'email
         * 
         * Prima di salvare, verifico che non esista già
         * un dipendente con la stessa email.
         * 
         * Optional.isPresent() restituisce true se l'optional
         * contiene un valore (email già esistente).
         */
        if(dipendenteRepository.findByEmail(dipendente.getEmail()).isPresent()){
            /**
             * Se l'email esiste già, lancio un'eccezione.
             * Questa eccezione verrà catturata dal controller
             * e restituirà un errore 400 Bad Request al client.
             */
            throw new IllegalArgumentException("email già esistente");
        }
        
        /**
         * Salva il dipendente nel database.
         * 
         * Il metodo save() di JpaRepository:
         * - Se l'ID è null: esegue un INSERT (nuovo record)
         * - Se l'ID è presente: esegue un UPDATE (aggiornamento)
         * 
         * Restituisce l'entità salvata con l'ID generato.
         */
        return dipendenteRepository.save(dipendente);
    }

    /**
     * {@inheritDoc}
     * 
     * @Transactional(readOnly = true) - Transazione in sola lettura
     * 
     * Questa annotazione ottimizza le prestazioni per le operazioni
     * che non modificano i dati:
     * - Il database non acquisisce lock di scrittura
     * - Hibernate non traccia le modifiche alle entity
     * - Migliora le prestazioni per query di grandi dataset
     */
    @Transactional(readOnly = true)
    @Override
    public List<Dipendente> trovaTutti() {
        /**
         * Recupera tutti i dipendenti dal database.
         * 
         * findAll() è un metodo fornito da JpaRepository che
         * esegue una SELECT * FROM dipendenti.
         * 
         * Restituisce una lista di tutte le entity presenti.
         */
        return dipendenteRepository.findAll();
    }

    /**
     * {@inheritDoc}
     * 
     * Transazione in sola lettura per ottimizzazione.
     */
    @Transactional(readOnly = true)
    @Override
    public Optional<Dipendente> trovaPerId(Long id) {
        /**
         * Recupera un dipendente per ID.
         * 
         * findById() restituisce un Optional:
         * - Se il dipendente esiste: Optional.contains(dipendente)
         * - Se non esiste: Optional.empty()
         * 
         * Questo pattern previene i NullPointerException e
         * forza il chiamante a gestire il caso "non trovato".
         */
        return dipendenteRepository.findById(id);
    }

    /**
     * {@inheritDoc}
     * 
     * Transazione in sola lettura per ottimizzazione.
     */
    @Transactional(readOnly = true)
    @Override
    public Optional<Dipendente> trovaPerEmail(String email) {
        /**
         * Recupera un dipendente per email.
         * 
         * Questo metodo chiama il metodo custom definito nel
         * DipendenteRepository (findByEmail).
         * 
         * Utilizzato per verificare l'unicità dell'email.
         */
        return dipendenteRepository.findByEmail(email);
    }

    /**
     * {@inheritDoc}
     * 
     * Transazione in sola lettura per ottimizzazione.
     */
    @Transactional(readOnly = true)
    @Override
    public List<Dipendente> trovaPerRuolo(String ruolo) {
        /**
         * Recupera tutti i dipendenti con un ruolo specifico.
         * 
         * Questo metodo chiama il metodo custom definito nel
         * DipendenteRepository (findByRuolo).
         * 
         * Esempio: trovaPerRuolo("Sviluppatore") restituisce
         * tutti i dipendenti che hanno ruolo "Sviluppatore".
         */
        return dipendenteRepository.findByRuolo(ruolo);
    }

    /**
     * {@inheritDoc}
     * 
     * Transazione in sola lettura per ottimizzazione.
     */
    @Transactional(readOnly = true)
    @Override
    public List<Dipendente> trovaConStipendioMaggioreDi(double stipendio) {
        /**
         * Recupera tutti i dipendenti con stipendio maggiore di un valore.
         * 
         * Questo metodo chiama il metodo custom definito nel
         * DipendenteRepository (findByStipendioGreaterThan).
         * 
         * Esempio: trovaConStipendioMaggioreDi(2000) restituisce
         * tutti i dipendenti con stipendio > 2000€.
         */
        return dipendenteRepository.findByStipendioGreaterThan(stipendio);
    }

    /**
     * {@inheritDoc}
     * 
     * Transazione in scrittura per aggiornamento dati.
     */
    @Transactional
    @Override
    public Dipendente aggiornaDipendente(Long id, Dipendente dipendenteAggiornato) {
        /**
         * Recupera il dipendente esistente dal database.
         * 
         * findById().orElseThrow():
         * - Se il dipendente esiste: lo restituisce
         * - Se non esiste: lancia IllegalArgumentException
         * 
         * Questo pattern gestisce elegantemente il caso "non trovato"
         * senza dover controllare esplicitamente con if-else.
         */
        Dipendente dipendente = dipendenteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Dipendente non trovato"));
        
        /**
         * Aggiorno i campi del dipendente esistente.
         * 
         * Uso i setter dell'entity per modificare solo i campi
         * specificati nel DTO ricevuto dal client.
         * 
         * Nota: Non aggiorno tutti i campi (es. email, dataAssunzione)
         * perché potrebbero essere considerati "soli lettura" o
         * richiedere logica di business aggiuntiva.
         */
        dipendente.setNome(dipendenteAggiornato.getNome());
        dipendente.setCognome(dipendenteAggiornato.getCognome());
        dipendente.setStipendio(dipendenteAggiornato.getStipendio());
        dipendente.setReparto(dipendenteAggiornato.getReparto());
        
        /**
         * Salvo le modifiche nel database.
         * 
         * Il metodo save() rileva che l'entity ha già un ID
         * e esegue un UPDATE invece di un INSERT.
         * 
         * Le modifiche vengono confermate alla fine del metodo
         * quando la transazione viene completata (commit).
         */
        return dipendenteRepository.save(dipendente);
    }

    /**
     * {@inheritDoc}
     * 
     * Transazione in scrittura per eliminazione dati.
     */
    @Transactional
    @Override
    public void elimina(Long id) {
        /**
         * Verifico che il dipendente esista prima di eliminare.
         * 
         * existsById() è più efficiente di findById() perché
         * esegue solo una query di esistenza (SELECT 1 FROM ...)
         * senza caricare tutti i campi dell'entity.
         */
        if(!dipendenteRepository.existsById(id)){
            /**
             * Se il dipendente non esiste, lancio un'eccezione.
             * Il controller gestirà l'eccezione e restituirà
             * un errore 404 Not Found al client.
             */
            throw new IllegalArgumentException("dipendente non trovato");
        }
        
        /**
         * Elimina il dipendente dal database.
         * 
         * deleteById() esegue una DELETE FROM dipendenti WHERE id = ?
         * 
         * Se il dipendente è associato ad altre entità (es. progetti),
         * il database potrebbe lanciare un'eccezione di foreign key
         * constraint violation.
         */
        dipendenteRepository.deleteById(id);
    }
}
