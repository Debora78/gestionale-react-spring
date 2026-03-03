package com.progetto.gestionale.service;

/**
 * ============================================================================
 * FILE: ProdottoService.java
 * ============================================================================
 * Interfaccia per il Service dei Prodotti.
 * Definisce il contratto (metodi che devono essere implementati)
 * per la logica di business relativa ai prodotti.
 * 
 * Pattern utilizzato: Service Layer Pattern
 * - Il service separa la logica di business dal controller
 * - Il controller gestisce le richieste HTTP
 * - Il service gestisce le regole di business e coordina i repository
 * 
 * Metodi definiti:
 * - CRUD completo: crea, leggi (tutti, per ID), aggiorna, elimina
 * 
 * @author Industriatech
 * @version 1.0
 */

import java.util.List;

import com.progetto.gestionale.dto.ProdottoDTO;

/**
 * Interfaccia ProdottoService
 * 
 * Questa interfaccia definisce i metodi che la classe implementativa
 * (ProdottoServiceImpl) dovrà obbligatoriamente implementare.
 * 
 * Nota: A differenza di DipendenteService, questo service usa i DTO
 * invece delle entity. Questo approccio è più coerente con l'uso
 * dei DTO per il trasferimento dati.
 */
public interface ProdottoService {

    /**
     * creaProdotto - Crea un nuovo prodotto
     * 
     * @param prodottoDTO Oggetto DTO con i dati del prodotto
     * @return Il prodotto salvato come DTO con ID generato
     * 
     * Logica di business:
     * - Converte il DTO in Entity (MapperUtils)
     * - Salva il prodotto nel database tramite il repository
     * - Converte l'entity salvata in DTO per la risposta
     * - Gestisce la transazione
     */
    ProdottoDTO creaProdotto(ProdottoDTO prodottoDTO);

    /**
     * trovaTuttiProdotti - Recupera tutti i prodotti dal database
     * 
     * @return Lista di tutti i prodotti come DTO
     * 
     * Logica di business:
     * - Recupera tutte le entity dal repository
     * - Converte ogni entity in DTO
     * - Restituisce la lista di DTO
     * 
     * Utilizzato per popolare la tabella nella pagina frontend.
     */
    List<ProdottoDTO> trovaTuttiProdotti();

    /**
     * trovaProdottoPerId - Recupera un prodotto per ID
     * 
     * @param id ID del prodotto da cercare
     * @return Il prodotto trovato come DTO
     * 
     * Logica di business:
     * - Verifica che il prodotto esista (altrimenti lancia eccezione)
     * - Converte l'entity in DTO
     * 
     * Utilizzato per:
     * - Recupero singolo prodotto
     * - Validazione prima di aggiornamenti
     */
    ProdottoDTO trovaProdottoPerId(Long id);

    /**
     * aggiornaProdotto - Aggiorna un prodotto esistente
     * 
     * @param id ID del prodotto da aggiornare
     * @param dettagliProdotto Oggetto DTO con i nuovi dati
     * @return Il prodotto aggiornato come DTO
     * 
     * Logica di business:
     * - Verifica che il prodotto esista (altrimenti lancia eccezione)
     * - Aggiorna i campi: titolo, descrizione, urlImmagine, prezzo,
     *   disponibile, quantitaMagazzino
     * - Salva le modifiche nel database
     * - Converte l'entity aggiornata in DTO
     * - Gestisce la transazione
     */
    ProdottoDTO aggiornaProdotto(Long id, ProdottoDTO dettagliProdotto);

    /**
     * eliminaProdotto - Elimina un prodotto dal database
     * 
     * @param id ID del prodotto da eliminare
     * 
     * Logica di business:
     * - Verifica che il prodotto esista (altrimenti lancia eccezione)
     * - Elimina il prodotto dal database
     * - Gestisce la transazione
     */
    void eliminaProdotto(Long id);
}
