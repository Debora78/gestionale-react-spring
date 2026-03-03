package com.progetto.gestionale.service.impl;

/**
 * ============================================================================
 * FILE: RepartoServiceImpl.java
 * ============================================================================
 * Implementazione concreta del service per i Reparti.
 * Contiene la logica di business effettiva per le operazioni sui reparti.
 * 
 * Pattern utilizzati:
 * - Service Layer Pattern: separa la logica di business dal controller
 * - Dependency Injection: il repository viene iniettato da Spring
 * - Transaction Management: ogni metodo pubblico è transazionale
 * 
 * @author Industriatech
 * @version 1.0
 */

import com.progetto.gestionale.entity.Reparto;
import com.progetto.gestionale.service.RepartoService;
import com.progetto.gestionale.repository.RepartoRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * @Service - Indica a Spring che questa classe è un bean di tipo Service
 */
@Service

/**
 * Classe RepartoServiceImpl
 * 
 * Implementa tutti i metodi definiti nell'interfaccia RepartoService.
 * È un service relativamente semplice perché il reparto non ha
 * relazioni in uscita (è un'entità "padre").
 */
public class RepartoServiceImpl implements RepartoService {
    
    /**
     * repartoRepository - Repository per l'accesso ai dati dei reparti
     * 
     * Il repository è un'interfaccia che estende JpaRepository.
     * Spring Data JPA crea automaticamente l'implementazione a runtime.
     */
    private final RepartoRepository repartoRepository;

    /**
     * Costruttore con dependency injection
     * 
     * @param repartoRepository Repository iniettato da Spring
     * 
     * Spring crea automaticamente l'oggetto RepartoRepository
     * e lo passa a questo costruttore quando istanzia il service.
     */
    public RepartoServiceImpl(RepartoRepository repartoRepository) {
        this.repartoRepository = repartoRepository;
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
     */
    @Transactional
    @Override
    public Reparto creaReparto(Reparto reparto) {
        /**
         * Salva il reparto nel database.
         * 
         * Il metodo save() di JpaRepository:
         * - Se l'ID è null: esegue un INSERT (nuovo record)
         * - Se l'ID è presente: esegue un UPDATE (aggiornamento)
         * 
         * L'unicità del nome è gestita dal database
         * (vincolo @Column(unique = true) nell'entity Reparto).
         * Se si prova a inserire un reparto con nome esistente,
         * il database lancerà un'eccezione di unique constraint.
         * 
         * Restituisce l'entità salvata con l'ID generato.
         */
        return repartoRepository.save(reparto);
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
    public List<Reparto> trovaTutti() {
        /**
         * Recupera tutti i reparti dal database.
         * 
         * findAll() è un metodo fornito da JpaRepository che
         * esegue una SELECT * FROM reparti.
         * 
         * Restituisce una lista di tutte le entity presenti.
         * 
         * Utilizzato per:
         * - Popolare la pagina Reparti (card view)
         * - Popolare le select nei form di Dipendenti e Progetti
         */
        return repartoRepository.findAll();
    }

    /**
     * {@inheritDoc}
     * 
     * Transazione in sola lettura per ottimizzazione.
     */
    @Transactional(readOnly = true)
    @Override
    public Optional<Reparto> trovaPerId(Long id) {
        /**
         * Recupera un reparto per ID.
         * 
         * findById() restituisce un Optional:
         * - Se il reparto esiste: Optional.contains(reparto)
         * - Se non esiste: Optional.empty()
         * 
         * Questo pattern previene i NullPointerException e
         * forza il chiamante a gestire il caso "non trovato".
         * 
         * Utilizzato per:
         * - Recupero singolo reparto
         * - Validazione prima di aggiornamenti
         * - Associazione reparto a dipendenti/progetti
         */
        return repartoRepository.findById(id);
    }

    /**
     * {@inheritDoc}
     * 
     * Transazione in sola lettura per ottimizzazione.
     */
    @Transactional(readOnly = true)
    @Override
    public Optional<Reparto> trovaPerNome(String nome) {
        /**
         * Recupera un reparto per nome.
         * 
         * Questo metodo chiama il metodo custom definito nel
         * RepartoRepository (findByNome).
         * 
         * Utilizzato per:
         * - Ricerca rapida per nome
         * - Verifica esistenza reparto
         * - Verifica unicità nome prima della creazione
         */
        return repartoRepository.findByNome(nome);
    }

    /**
     * {@inheritDoc}
     * 
     * Transazione in scrittura per aggiornamento dati.
     */
    @Transactional
    @Override
    public Reparto aggiornaReparto(Long id, Reparto repartoAggiornato) {
        /**
         * Recupera il reparto esistente dal database.
         * 
         * findById().orElseThrow():
         * - Se il reparto esiste: lo restituisce
         * - Se non esiste: lancia IllegalArgumentException
         * 
         * Questo pattern gestisce elegantemente il caso "non trovato"
         * senza dover controllare esplicitamente con if-else.
         */
        Reparto reparto = repartoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reparto non trovato"));
        
        /**
         * Aggiorno i campi del reparto esistente.
         * 
         * Uso i setter dell'entity per modificare solo i campi
         * specificati nel DTO ricevuto dal client.
         * 
         * Campi aggiornabili:
         * - nome: nome del reparto (deve essere unico)
         * - descrizione: descrizione delle attività
         */
        reparto.setNome(repartoAggiornato.getNome());
        reparto.setDescrizione(repartoAggiornato.getDescrizione());
        
        /**
         * Salvo le modifiche nel database.
         * 
         * Il metodo save() rileva che l'entity ha già un ID
         * e esegue un UPDATE invece di un INSERT.
         * 
         * Le modifiche vengono confermate alla fine del metodo
         * quando la transazione viene completata (commit).
         * 
         * Se il nuovo nome esiste già, il database lancerà
         * un'eccezione di unique constraint violation.
         */
        return repartoRepository.save(reparto);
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
         * Elimina il reparto dal database.
         * 
         * deleteById() esegue una DELETE FROM reparti WHERE id = ?
         * 
         * ATTENZIONE: L'eliminazione potrebbe fallire se il reparto
         * è associato a dipendenti o progetti (vincoli di integrità
         * referenziale). In quel caso, il database lancerà un'eccezione
         * di foreign key constraint violation.
         * 
         * Best practice: Prima di eliminare, verificare che il reparto
         * non abbia dipendenti o progetti associati.
         * 
         * Il controller dovrebbe catturare questa eccezione e
         * restituire un messaggio di errore appropriato al client.
         */
        repartoRepository.deleteById(id);
    }
}
