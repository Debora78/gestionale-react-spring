package com.progetto.gestionale.controller;

/**
 * ============================================================================
 * FILE: ProdottoController.java
 * ============================================================================
 * Controller REST per la gestione delle API dei Prodotti.
 * Espone gli endpoint HTTP per operazioni CRUD sui prodotti.
 * 
 * Endpoint esposti:
 * - GET    /api/prodotti           - Ottieni tutti i prodotti
 * - POST   /api/prodotti           - Crea nuovo prodotto
 * - GET    /api/prodotti/{id}      - Ottieni prodotto per ID
 * - PUT    /api/prodotti/{id}      - Aggiorna prodotto
 * - DELETE /api/prodotti/{id}      - Elimina prodotto
 * 
 * @author Industriatech
 * @version 1.0
 */

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.progetto.gestionale.dto.ProdottoDTO;
import com.progetto.gestionale.response.ApiResponse;
import com.progetto.gestionale.service.ProdottoService;

/**
 * @RestController - Classe controller che restituisce JSON
 * @RequestMapping - Path base per tutti gli endpoint
 */
@RestController
@RequestMapping("/api/prodotti")
public class ProdottoController {

    /**
     * prodottoService - Service per la logica di business dei prodotti
     * Iniettato automaticamente da Spring tramite costruttore
     */
    private final ProdottoService prodottoService;

    /**
     * Costruttore con dependency injection
     * @param prodottoService Service per operazioni sui prodotti
     */
    public ProdottoController(ProdottoService prodottoService){
        this.prodottoService = prodottoService;
    }

    // ==========================================================================
    // READ - Lettura prodotti
    // ==========================================================================

    /**
     * tuttiProdotti - Recupera tutti i prodotti dal database
     * 
     * @return ResponseEntity con lista di ProdottoDTO e status 200
     * 
     * @GetMapping - Mappa richieste GET su /api/prodotti
     * 
     * Questo endpoint è chiamato all'avvio della pagina Prodotti
     * per popolare la tabella con tutti i prodotti esistenti.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<ProdottoDTO>>> tuttiProdotti(){
        /**
         * Chiama il service per ottenere tutti i prodotti
         * Il service restituisce già una lista di DTO
         */
        List<ProdottoDTO> tuttiProdotti = prodottoService.trovaTuttiProdotti();
        
        /**
         * Restituisce risposta HTTP 200 (OK) con:
         * - status: 200
         * - message: "OK"
         * - data: lista di tutti i prodotti
         */
        return ResponseEntity.ok(new ApiResponse<>(200, "OK", tuttiProdotti));
    }

    // ==========================================================================
    // CREATE - Creazione nuovo prodotto
    // ==========================================================================

    /**
     * creaProdotto - Crea un nuovo prodotto
     * 
     * @param prodottoDTO Oggetto ricevuto nel body della richiesta JSON
     * @return ResponseEntity con prodotto creato e status 201 (Created)
     * 
     * @PostMapping - Mappa richieste POST su /api/prodotti
     * @RequestBody - Deserializza JSON in oggetto ProdottoDTO
     */
    @PostMapping
    public ResponseEntity<ApiResponse<ProdottoDTO>> creaProdotto(
            @RequestBody ProdottoDTO prodottoDTO) {
        /**
         * Chiama il service per creare il prodotto
         * Il service gestisce la persistenza su database
         */
        ProdottoDTO nuovoProdotto = prodottoService.creaProdotto(prodottoDTO);
        
        /**
         * Restituisce HTTP 201 (Created) con il prodotto appena creato
         */
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(201, "Creato", nuovoProdotto));
    }

    // ==========================================================================
    // READ BY ID - Lettura prodotto singolo
    // ==========================================================================

    /**
     * trovaProdotto - Recupera un prodotto per ID
     * 
     * @param id ID del prodotto (estratto dall'URL)
     * @return ResponseEntity con ProdottoDTO
     * 
     * @GetMapping("/{id}") - Mappa GET su /api/prodotti/{id}
     * @PathVariable - Estrae il valore {id} dall'URL
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProdottoDTO>> trovaProdotto(
            @PathVariable Long id) {
        ProdottoDTO prodotto = prodottoService.trovaProdottoPerId(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "OK", prodotto));
    }

    // ==========================================================================
    // UPDATE - Aggiornamento prodotto
    // ==========================================================================

    /**
     * aggiornaProdotto - Aggiorna un prodotto esistente
     * 
     * @param id ID del prodotto da aggiornare
     * @param prodottoDTO Nuovi dati del prodotto
     * @return ResponseEntity con prodotto aggiornato
     * 
     * @PutMapping - Mappa richieste PUT su /api/prodotti/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProdottoDTO>> aggiornaProdotto(
            @PathVariable Long id,
            @RequestBody ProdottoDTO prodottoDTO) {
        ProdottoDTO prodottoAggiornato = prodottoService.aggiornaProdotto(id, prodottoDTO);
        return ResponseEntity.ok(new ApiResponse<>(200, "Aggiornato", prodottoAggiornato));
    }

    // ==========================================================================
    // DELETE - Eliminazione prodotto
    // ==========================================================================

    /**
     * eliminaProdotto - Elimina un prodotto dal database
     * 
     * @param id ID del prodotto da eliminare
     * @return ResponseEntity con status 200 (OK)
     * 
     * @DeleteMapping - Mappa richieste DELETE su /api/prodotti/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminaProdotto(
            @PathVariable Long id) {
        prodottoService.eliminaProdotto(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "Eliminato", null));
    }
}
