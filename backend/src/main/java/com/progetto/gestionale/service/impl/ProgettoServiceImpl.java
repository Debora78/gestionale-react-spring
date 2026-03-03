package com.progetto.gestionale.service.impl;

/**
 * ============================================================================
 * FILE: ProgettoServiceImpl.java
 * ============================================================================
 * Implementazione concreta del service per i Progetti.
 * Contiene la logica di business effettiva per le operazioni sui progetti.
 * 
 * Particolarità:
 * - Gestisce relazioni complesse (reparto uno-a-molti, dipendenti molti-a-molti)
 * - Coordina più repository (Progetto, Reparto, Dipendente)
 * - Converte tra DTO e Entity per le relazioni
 * 
 * @author Industriatech
 * @version 1.0
 */

import com.progetto.gestionale.dto.ProgettoDTO;
import com.progetto.gestionale.entity.Progetto;
import com.progetto.gestionale.entity.Reparto;
import com.progetto.gestionale.entity.Dipendente;
import com.progetto.gestionale.repository.DipendenteRepository;
import com.progetto.gestionale.repository.ProgettoRepository;
import com.progetto.gestionale.repository.RepartoRepository;
import com.progetto.gestionale.service.ProgettoService;
import com.progetto.gestionale.util.MapperUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * @Service - Indica a Spring che questa classe è un bean di tipo Service
 */
@Service

/**
 * Classe ProgettoServiceImpl
 * 
 * Implementa tutti i metodi definiti nell'interfaccia ProgettoService.
 * Gestisce le relazioni con Reparto e Dipendente.
 */
public class ProgettoServiceImpl implements ProgettoService {

    /**
     * progettoRepository - Repository per l'accesso ai dati dei progetti
     */
    private final ProgettoRepository progettoRepository;
    
    /**
     * repartoRepository - Repository per l'accesso ai dati dei reparti
     * 
     * Necessario per recuperare il reparto associato al progetto.
     */
    private final RepartoRepository repartoRepository;
    
    /**
     * dipendenteRepository - Repository per l'accesso ai dati dei dipendenti
     * 
     * Necessario per recuperare la lista dei dipendenti assegnati al progetto.
     */
    private final DipendenteRepository dipendenteRepository;

    /**
     * Costruttore con dependency injection multipla
     * 
     * @param progettoRepository Repository per i progetti
     * @param repartoRepository Repository per i reparti
     * @param dipendenteRepository Repository per i dipendenti
     * 
     * Spring inietta automaticamente tutti e tre i repository.
     */
    public ProgettoServiceImpl(ProgettoRepository progettoRepository,
                               RepartoRepository repartoRepository,
                               DipendenteRepository dipendenteRepository) {
        this.progettoRepository = progettoRepository;
        this.repartoRepository = repartoRepository;
        this.dipendenteRepository = dipendenteRepository;
    }

    /**
     * {@inheritDoc}
     * 
     * @Transactional - Esegue il metodo in una transazione
     * 
     * Creazione progetto con relazioni:
     * 1. Verifica unicità del nome
     * 2. Converte DTO in Entity
     * 3. Recupera e associa il reparto
     * 4. Recupera e associa i dipendenti
     * 5. Salva il progetto
     */
    @Transactional
    @Override
    public Progetto creaProgetto(ProgettoDTO dto) {
        /**
         * Regola di business: unicità del nome del progetto
         * 
         * Verifico che non esista già un progetto con lo stesso nome.
         * Optional.isPresent() restituisce true se il progetto esiste già.
         */
        if (progettoRepository.findByNome(dto.getNome()).isPresent()){
            throw new IllegalArgumentException("progetto gia esistente");
        }

        /**
         * Converte il DTO in Entity base (senza relazioni).
         * 
         * MapperUtils.toProgettoEntity() copia solo i campi semplici:
         * nome, budget, dataInizio, dataFine.
         * 
         * Le relazioni (reparto, dipendenti) vengono gestite separatamente.
         */
        Progetto progetto = MapperUtils.toProgettoEntity(dto);

        /**
         * Recupera il reparto dal database usando l'ID dal DTO.
         * 
         * findById().orElseThrow():
         * - Se il reparto esiste: lo restituisce
         * - Se non esiste: lancia IllegalArgumentException
         * 
         * Questo garantisce che il progetto sia associato a un reparto valido.
         */
        Reparto reparto = repartoRepository.findById(dto.getRepartoId())
                .orElseThrow(() -> new IllegalArgumentException("reparto non trovato"));

        /**
         * Recupera tutti i dipendenti dalla lista di ID.
         * 
         * findAllById() accetta una Collection di ID e restituisce
         * solo le entity che esistono effettivamente.
         * 
         * Esempio: se dto.getDipendentiId() = [1, 5, 10],
         * il repository restituisce i dipendenti con quegli ID.
         */
        List<Dipendente> dipendenti = dipendenteRepository.findAllById(dto.getDipendentiId());

        /**
         * Associo il reparto al progetto.
         * 
         * Imposto la foreign key reparto_id nel progetto.
         * Questa è la relazione uno-a-molti: un reparto ha molti progetti.
         */
        progetto.setReparto(reparto);

        /**
         * Associo i dipendenti al progetto.
         * 
         * Questa è la relazione molti-a-molti:
         * - Un progetto può avere molti dipendenti
         * - Un dipendente può lavorare su molti progetti
         * 
         * Hibernate aggiornerà la tabella di join "progetti_dipendenti"
         * con le coppie (progetto_id, dipendente_id).
         */
        progetto.setDipendenti(dipendenti);

        /**
         * Salva il progetto nel database.
         * 
         * Il salvataggio è cascading:
         * - Salva il progetto
         * - Aggiorna la tabella di join per i dipendenti
         * - Mantiene il riferimento al reparto
         */
        return progettoRepository.save(progetto);
    }

    /**
     * {@inheritDoc}
     * 
     * @Transactional(readOnly = true) - Transazione in sola lettura
     * 
     * Ottimizzazione per query che non modificano dati.
     */
    @Transactional(readOnly = true)
    @Override
    public List<Progetto> trovaTutti() {
        /**
         * Recupera tutti i progetti dal database.
         * 
         * findAll() esegue una SELECT * FROM progetti.
         * 
         * I progetti includono le relazioni con reparto e dipendenti
         * (caricate lazy, cioè solo quando accessibili).
         */
        return progettoRepository.findAll();
    }

    /**
     * {@inheritDoc}
     * 
     * Transazione in sola lettura per ottimizzazione.
     */
    @Transactional(readOnly = true)
    @Override
    public Optional<Progetto> trovaPerId(long id) {
        /**
         * Recupera un progetto per ID.
         * 
         * findById() restituisce un Optional:
         * - Se il progetto esiste: Optional.contains(progetto)
         * - Se non esiste: Optional.empty()
         */
        return progettoRepository.findById(id);
    }

    /**
     * {@inheritDoc}
     * 
     * Transazione in sola lettura per ottimizzazione.
     */
    @Transactional(readOnly = true)
    @Override
    public Optional<Progetto> trovaPerNome(String nome) {
        /**
         * Recupera un progetto per nome.
         * 
         * Questo metodo chiama il metodo custom definito nel
         * ProgettoRepository (findByNome).
         * 
         * Utilizzato per:
         * - Ricerca rapida per nome
         * - Verifica unicità nome
         */
        return progettoRepository.findByNome(nome);
    }

    /**
     * {@inheritDoc}
     * 
     * @Transactional - Transazione in scrittura per aggiornamento.
     */
    @Transactional
    @Override
    public Progetto aggiornaProgetto(Long id, Progetto progettoAggiornato) {
        /**
         * Recupera il progetto esistente dal database.
         * 
         * findById().orElseThrow():
         * - Se il progetto esiste: lo restituisce
         * - Se non esiste: lancia IllegalArgumentException
         */
        Progetto progetto = progettoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("progetto non trovato"));
        
        /**
         * Aggiorno i campi del progetto.
         * 
         * Nota: Aggiorno solo nome, budget e dataFine.
         * dataInizio e le relazioni (reparto, dipendenti) non sono
         * aggiornate in questa implementazione base.
         */
        progetto.setNome(progettoAggiornato.getNome());
        progetto.setBudget(progettoAggiornato.getBudget());
        progetto.setDataFine(progettoAggiornato.getDataFine());

        /**
         * Salvo le modifiche nel database.
         * 
         * Il metodo save() esegue un UPDATE perché l'ID è presente.
         */
        return progettoRepository.save(progetto);
    }

    /**
     * {@inheritDoc}
     * 
     * Transazione in scrittura per eliminazione.
     */
    @Transactional
    @Override
    public void elimina(Long id) {
        /**
         * Verifico che il progetto esista prima di eliminare.
         * 
         * existsById() è più efficiente di findById() perché
         * esegue solo una query di esistenza.
         */
        if(!progettoRepository.existsById(id)){
            throw new IllegalArgumentException("Progetto non trovato");
        }
        
        /**
         * Elimina il progetto dal database.
         * 
         * deleteById() esegue una DELETE FROM progetti WHERE id = ?
         * 
         * Hibernate gestisce automaticamente la pulizia della
         * tabella di join progetti_dipendenti.
         */
        progettoRepository.deleteById(id);
    }
}
