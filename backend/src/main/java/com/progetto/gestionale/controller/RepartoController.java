package com.progetto.gestionale.controller;

/**
 * ============================================================================
 * FILE: RepartoController.java
 * ============================================================================
 * Controller REST per la gestione delle API dei Reparti.
 * Espone gli endpoint HTTP per operazioni CRUD sui reparti aziendali.
 * 
 * Endpoint esposti:
 * - POST   /api/reparti             - Crea nuovo reparto
 * - GET    /api/reparti             - Ottieni tutti i reparti
 * - GET    /api/reparti/{id}        - Ottieni reparto per ID
 * - GET    /api/reparti/search      - Cerca reparto per nome
 * - PUT    /api/reparti/{id}        - Aggiorna reparto
 * - DELETE /api/reparti/{id}        - Elimina reparto
 * 
 * @author Industriatech
 * @version 1.0
 */

import com.progetto.gestionale.dto.RepartoDTO;
import com.progetto.gestionale.entity.Reparto;
import com.progetto.gestionale.response.ApiResponse;
import com.progetto.gestionale.service.RepartoService;
import com.progetto.gestionale.util.MapperUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @RestController - Classe controller che restituisce JSON
 * @RequestMapping - Path base per tutti gli endpoint
 */
@RestController
@RequestMapping("/api/reparti")
public class RepartoController {

    /**
     * repartoService - Service per la logica di business dei reparti
     * Iniettato automaticamente da Spring tramite costruttore
     */
    private final RepartoService repartoService;

    /**
     * Costruttore con dependency injection
     * @param repartoService Service per operazioni sui reparti
     */
    public RepartoController(RepartoService repartoService) {
        this.repartoService = repartoService;
    }

    // ==========================================================================
    // CREATE - Creazione nuovo reparto
    // ==========================================================================

    /**
     * creaReparto - Crea un nuovo reparto aziendale
     * 
     * @param dto Oggetto RepartoDTO ricevuto nel body JSON
     * @return ResponseEntity con reparto creato e status 201
     * 
     * @PostMapping - Mappa richieste POST su /api/reparti
     * @RequestBody - Deserializza JSON in RepartoDTO
     * 
     * Il reparto deve avere:
     * - nome: nome unico del reparto (es. "Amministrazione")
     * - descrizione: opzionale, descrive le attività del reparto
     */
    @PostMapping
    public ResponseEntity<ApiResponse<RepartoDTO>> creaReparto(
            @RequestBody RepartoDTO dto){
        try{
            /**
             * Converte DTO in Entity per il salvataggio
             * MapperUtils gestisce la conversione
             */
            Reparto saved = repartoService.creaReparto(
                MapperUtils.toRepartoEntity(dto)
            );
            
            /**
             * Restituisce HTTP 201 (Created) con messaggio
             * "Reparto creato" e il DTO del reparto salvato
             */
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(201, "Reparto creato", 
                        MapperUtils.toRepartoDTO(saved)));
        } catch(IllegalArgumentException e){
            /**
             * Se errore di validazione (es. nome duplicato)
             * restituisce 400 Bad Request
             */
            return ResponseEntity.badRequest()
                .body(new ApiResponse<>(400, e.getMessage(), null));
        }
    }

    // ==========================================================================
    // READ - Lettura reparti
    // ==========================================================================

    /**
     * trovaTutti - Recupera tutti i reparti dal database
     * 
     * @return ResponseEntity con lista di RepartoDTO e status 200
     * 
     * @GetMapping - Mappa richieste GET su /api/reparti
     * 
     * Questo endpoint è usato per popolare la pagina Reparti
     * e le select nei form di Dipendenti e Progetti.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<RepartoDTO>>> trovaTutti(){
        /**
         * Stream API per convertire lista Entity in lista DTO
         */
        List<RepartoDTO> dtos = repartoService.trovaTutti()
                .stream()
                .map(MapperUtils::toRepartoDTO)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(new ApiResponse<>(200, "OK", dtos));
    }

    /**
     * trovaPerId - Recupera un reparto per ID
     * 
     * @param id ID del reparto (estratto dall'URL)
     * @return ResponseEntity con RepartoDTO o 404 se non trovato
     * 
     * @GetMapping("/{id}") - Mappa GET su /api/reparti/{id}
     * @PathVariable - Estrae il valore {id} dall'URL
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RepartoDTO>> trovaPerId(
            @PathVariable Long id){
        return repartoService.trovaPerId(id)
                .map(r -> ResponseEntity.ok(
                    new ApiResponse<>(200, "OK", MapperUtils.toRepartoDTO(r))
                ))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(404, "Reparto non trovato", null))
                );
    }

    // ==========================================================================
    // SEARCH - Ricerca reparti
    // ==========================================================================

    /**
     * trovaPerNome - Cerca un reparto per nome
     * 
     * @param nome Nome del reparto da cercare
     * @return ResponseEntity con RepartoDTO o 404
     * 
     * @GetMapping("/search") - Endpoint di ricerca
     * @RequestParam - Estrae parametro dalla query string (?nome=...)
     */
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<RepartoDTO>> trovaPerNome(
            @RequestParam String nome){
        return repartoService.trovaPerNome(nome)
                .map(r -> ResponseEntity.ok(
                    new ApiResponse<>(200, "OK", MapperUtils.toRepartoDTO(r))
                ))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(404, "Reparto non trovato", null))
                );
    }

    // ==========================================================================
    // UPDATE - Aggiornamento reparto
    // ==========================================================================

    /**
     * aggiornaReparto - Aggiorna un reparto esistente
     * 
     * @param id ID del reparto da aggiornare
     * @param dto Nuovi dati del reparto
     * @return ResponseEntity con reparto aggiornato o 404
     * 
     * @PutMapping - Mappa richieste PUT su /api/reparti/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<RepartoDTO>> aggiornaReparto(
            @PathVariable Long id, 
            @RequestBody RepartoDTO dto){
        try{
            /**
             * Converte DTO in Entity e aggiorna
             */
            Reparto updated = repartoService.aggiornaReparto(
                id, 
                MapperUtils.toRepartoEntity(dto)
            );
            
            return ResponseEntity.ok(
                new ApiResponse<>(200, "Aggiornato", MapperUtils.toRepartoDTO(updated))
            );
        } catch(IllegalArgumentException e){
            /**
             * Se il reparto non esiste, restituisce 404
             */
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>(404, e.getMessage(), null));
        }
    }

    // ==========================================================================
    // DELETE - Eliminazione reparto
    // ==========================================================================

    /**
     * elimina - Elimina un reparto dal database
     * 
     * @param id ID del reparto da eliminare
     * @return ResponseEntity con status 200 o 404
     * 
     * @DeleteMapping - Mappa richieste DELETE su /api/reparti/{id}
     * 
     * ATTENZIONE: L'eliminazione potrebbe fallire se il reparto
     * è associato a dipendenti o progetti (vincoli di integrità).
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> elimina(@PathVariable Long id){
        try{
            repartoService.elimina(id);
            return ResponseEntity.ok(new ApiResponse<>(200, "Eliminato", null));
        } catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>(404, "Reparto non trovato", null));
        }
    }
}
