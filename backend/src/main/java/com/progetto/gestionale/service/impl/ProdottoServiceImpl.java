package com.progetto.gestionale.service.impl;

/**
 * ============================================================================
 * FILE: ProdottoServiceImpl.java
 * ============================================================================
 * Implementazione concreta del service per i Prodotti.
 * Contiene la logica di business effettiva per le operazioni sui prodotti.
 * 
 * Pattern utilizzati:
 * - Service Layer Pattern: separa la logica di business dal controller
 * - Dependency Injection: il repository viene iniettato da Spring
 * - Transaction Management: ogni metodo pubblico è transazionale
 * - DTO Pattern: usa i DTO per il trasferimento dati
 * 
 * @author Industriatech
 * @version 1.0
 */

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.progetto.gestionale.dto.ProdottoDTO;
import com.progetto.gestionale.entity.Prodotto;
import com.progetto.gestionale.repository.ProdottoRepository;
import com.progetto.gestionale.service.ProdottoService;
import com.progetto.gestionale.util.MapperUtils;

import jakarta.transaction.Transactional;

/**
 * @Service - Indica a Spring che questa classe è un bean di tipo Service
 */
@Service

/**
 * Classe ProdottoServiceImpl
 * 
 * Implementa tutti i metodi definiti nell'interfaccia ProdottoService.
 * Usa i DTO per tutto il flusso di dati (input e output).
 */
public class ProdottoServiceImpl implements ProdottoService {

    /**
     * prodottoRepository - Repository per l'accesso ai dati
     * 
     * Il repository è un'interfaccia che estende JpaRepository.
     * Spring Data JPA crea automaticamente l'implementazione a runtime.
     */
    private final ProdottoRepository prodottoRepository;

    /**
     * Costruttore con dependency injection
     * 
     * @param prodottoRepository Repository iniettato da Spring
     */
    public ProdottoServiceImpl(ProdottoRepository prodottoRepository) {
        this.prodottoRepository = prodottoRepository;
    }

    /**
     * {@inheritDoc}
     * 
     * @Transactional - Esegue il metodo in una transazione
     */
    @Override
    @Transactional
    public ProdottoDTO creaProdotto(ProdottoDTO prodottoDTO) {
        /**
         * Converte il DTO in Entity usando MapperUtils.
         * 
         * MapperUtils è una classe di utilità che gestisce
         * la conversione tra DTO e Entity senza logica di business.
         */
        Prodotto prodotto = MapperUtils.toProdottoEntity(prodottoDTO);
        
        /**
         * Salva il prodotto nel database.
         * 
         * Il metodo save() esegue un INSERT perché l'ID è null.
         * Restituisce l'entità salvata con l'ID generato.
         */
        Prodotto prodottoSalvato = prodottoRepository.save(prodotto);
        
        /**
         * Converte l'entity salvata in DTO per la risposta.
         * 
         * Il client riceve solo i dati necessari, non la struttura
         * interna dell'entity JPA.
         */
        return MapperUtils.toProdottoDTO(prodottoSalvato);
    }

    /**
     * {@inheritDoc}
     * 
     * Transazione in scrittura (anche se è una lettura, la conversione
     * DTO-Entity potrebbe richiedere lazy loading).
     */
    @Override
    @Transactional
    public List<ProdottoDTO> trovaTuttiProdotti() {
        /**
         * Stream API per convertire lista Entity in lista DTO.
         * 
         * .stream() - Crea uno stream dalla lista di entity
         * .map() - Applica la conversione a ogni elemento
         * .collect() - Raccoglie i risultati in una nuova lista
         * 
         * Collectors.toList() crea una lista immutabile dai risultati.
         */
        return prodottoRepository.findAll()
                .stream()
                .map(MapperUtils::toProdottoDTO)
                .collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     * 
     * Transazione per gestione lazy loading.
     */
    @Transactional
    @Override
    public ProdottoDTO trovaProdottoPerId(Long id) {
        /**
         * Recupera il prodotto per ID con gestione errore.
         * 
         * findById().orElseThrow():
         * - Se il prodotto esiste: lo restituisce
         * - Se non esiste: lancia RuntimeException
         * 
         * Questo pattern gestisce elegantemente il caso "non trovato".
         */
        Prodotto prodotto = prodottoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prodotto non trovato con id: " + id));
        
        /**
         * Converte l'entity in DTO per la risposta.
         */
        return MapperUtils.toProdottoDTO(prodotto);
    }

    /**
     * {@inheritDoc}
     * 
     * Transazione in scrittura per aggiornamento.
     */
    @Override
    @Transactional
    public ProdottoDTO aggiornaProdotto(Long id, ProdottoDTO dettagliProdotto) {
        /**
         * Recupera il prodotto esistente dal database.
         * 
         * Se non esiste, lancia un'eccezione con messaggio descrittivo.
         */
        Prodotto prodottoEsistente = prodottoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prodotto non trovato con id: " + id));

        /**
         * Aggiorno tutti i campi del prodotto.
         * 
         * Uso i getter del DTO per leggere i nuovi valori
         * e i setter dell'entity per applicarli.
         */
        prodottoEsistente.setTitolo(dettagliProdotto.getTitolo());
        prodottoEsistente.setDescrizione(dettagliProdotto.getDescrizione());
        prodottoEsistente.setUrlImmagine(dettagliProdotto.getUrlImmagine());
        prodottoEsistente.setPrezzo(dettagliProdotto.getPrezzo());
        prodottoEsistente.setDisponibile(dettagliProdotto.getDisponibile());
        prodottoEsistente.setQuantitaMagazzino(dettagliProdotto.getQuantitaMagazzino());

        /**
         * Salvo le modifiche nel database.
         * 
         * Il metodo save() esegue un UPDATE perché l'ID è presente.
         */
        Prodotto prodottoAggiornato = prodottoRepository.save(prodottoEsistente);
        
        /**
         * Converte l'entity aggiornata in DTO per la risposta.
         */
        return MapperUtils.toProdottoDTO(prodottoAggiornato);
    }

    /**
     * {@inheritDoc}
     * 
     * Transazione in scrittura per eliminazione.
     */
    @Override
    @Transactional
    public void eliminaProdotto(Long id) {
        /**
         * Verifico che il prodotto esista prima di eliminare.
         * 
         * existsById() è più efficiente di findById() perché
         * non carica tutti i campi dell'entity.
         */
        if (!prodottoRepository.existsById(id)) {
            throw new RuntimeException("Prodotto non trovato con id: " + id);
        }
        
        /**
         * Elimina il prodotto dal database.
         * 
         * deleteById() esegue una DELETE FROM prodotti WHERE id = ?
         */
        prodottoRepository.deleteById(id);
    }
}
