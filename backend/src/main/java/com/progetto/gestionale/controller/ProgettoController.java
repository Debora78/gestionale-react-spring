package com.progetto.gestionale.controller;

/**
 * ============================================================================
 * FILE: ProgettoController.java
 * ============================================================================
 * Controller REST per la gestione delle API dei Progetti.
 * Espone gli endpoint HTTP per operazioni CRUD sui progetti.
 * 
 * Endpoint esposti:
 * - POST   /api/progetti            - Crea nuovo progetto
 * - GET    /api/progetti            - Ottieni tutti i progetti
 * - GET    /api/progetti/{id}       - Ottieni progetto per ID
 * - GET    /api/progetti/search     - Cerca progetto per nome
 * - PUT    /api/progetti/{id}       - Aggiorna progetto
 * - DELETE /api/progetti/{id}       - Elimina progetto
 * 
 * @author Industriatech
 * @version 1.0
 */

import com.progetto.gestionale.dto.ProgettoDTO;
import com.progetto.gestionale.entity.Progetto;
import com.progetto.gestionale.response.ApiResponse;
import com.progetto.gestionale.service.ProgettoService;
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
@RequestMapping("/api/progetti")
public class ProgettoController {

    /**
     * progettoService - Service per la logica di business dei progetti
     * Iniettato automaticamente da Spring tramite costruttore
     */
    private final ProgettoService progettoService;

    /**
     * Costruttore con dependency injection
     * @param progettoService Service per operazioni sui progetti
     */
    public ProgettoController(ProgettoService progettoService) {
        this.progettoService = progettoService;
    }

    // ==========================================================================
    // CREATE - Creazione nuovo progetto
    // ==========================================================================

    /**
     * creaProgetto - Crea un nuovo progetto
     * 
     * @param dto Oggetto ProgettoDTO ricevuto nel body JSON
     * @return ResponseEntity con progetto creato e status 201
     * 
     * @PostMapping - Mappa richieste POST su /api/progetti
     * @RequestBody - Deserializza JSON in ProgettoDTO
     * 
     * Il progetto può includere:
     * - repartoId: reparto responsabile
     * - dipendentiId: lista ID dipendenti assegnati
     */
    @PostMapping
    public ResponseEntity<ApiResponse<ProgettoDTO>> creaProgetto(
            @RequestBody ProgettoDTO dto){
        try{
            /**
             * Chiama il service per creare il progetto
             * Il service gestisce anche le relazioni con reparto e dipendenti
             */
            Progetto saved = progettoService.creaProgetto(dto);
            
            /**
             * Converte l'entity salvata in DTO per la risposta
             * MapperUtils gestisce la conversione Entity <-> DTO
             */
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(201, "Creato", MapperUtils.toProgettoDTO(saved)));
        } catch(IllegalArgumentException e){
            /**
             * Se errore di validazione (es. reparto non trovato)
             * restituisce 400 Bad Request
             */
            return ResponseEntity.badRequest()
                .body(new ApiResponse<>(400, e.getMessage(), null));
        }
    }

    // ==========================================================================
    // READ - Lettura progetti
    // ==========================================================================

    /**
     * trovaTutti - Recupera tutti i progetti dal database
     * 
     * @return ResponseEntity con lista di ProgettoDTO e status 200
     * 
     * @GetMapping - Mappa richieste GET su /api/progetti
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<ProgettoDTO>>> trovaTutti(){
        /**
         * Stream API per convertire lista Entity in lista DTO
         * 
         * .stream() - Crea stream dalla lista
         * .map() - Applica conversione a ogni elemento
         * .collect() - Raccoglie in nuova lista
         */
        List<ProgettoDTO> dtos = progettoService.trovaTutti()
                .stream()
                .map(MapperUtils::toProgettoDTO)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(new ApiResponse<>(200, "OK", dtos));
    }

    /**
     * trovaPerId - Recupera un progetto per ID
     * 
     * @param id ID del progetto (estratto dall'URL)
     * @return ResponseEntity con ProgettoDTO o 404 se non trovato
     * 
     * @GetMapping("/{id}") - Mappa GET su /api/progetti/{id}
     * @PathVariable - Estrae il valore {id} dall'URL
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProgettoDTO>> trovaPerId(
            @PathVariable long id){
        return progettoService.trovaPerId(id)
                .map(p -> ResponseEntity.ok(
                    new ApiResponse<>(200, "OK", MapperUtils.toProgettoDTO(p))
                ))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(404, "Progetto non trovato", null))
                );
    }

    // ==========================================================================
    // SEARCH - Ricerca progetti
    // ==========================================================================

    /**
     * trovaPerNome - Cerca un progetto per nome
     * 
     * @param nome Nome del progetto da cercare
     * @return ResponseEntity con ProgettoDTO o 404
     * 
     * @GetMapping("/search") - Endpoint di ricerca
     * @RequestParam - Estrae parametro dalla query string (?nome=...)
     */
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<ProgettoDTO>> trovaPerNome(
            @RequestParam String nome){
        return progettoService.trovaPerNome(nome)
                .map(p -> ResponseEntity.ok(
                    new ApiResponse<>(200, "OK", MapperUtils.toProgettoDTO(p))
                ))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(404, "Progetto non trovato", null))
                );
    }

    // ==========================================================================
    // UPDATE - Aggiornamento progetto
    // ==========================================================================

    /**
     * aggiornaProgetto - Aggiorna un progetto esistente
     * 
     * @param id ID del progetto da aggiornare
     * @param dto Nuovi dati del progetto
     * @return ResponseEntity con progetto aggiornato o 404
     * 
     * @PutMapping - Mappa richieste PUT su /api/progetti/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProgettoDTO>> aggiornaProgetto(
            @PathVariable Long id, 
            @RequestBody ProgettoDTO dto){
        try{
            /**
             * Converte DTO in Entity per l'aggiornamento
             * MapperUtils gestisce la conversione
             */
            Progetto aggiornamento = MapperUtils.toProgettoEntity(dto);
            
            /**
             * Chiama il service per aggiornare il progetto
             */
            Progetto updated = progettoService.aggiornaProgetto(id, aggiornamento);
            
            return ResponseEntity.ok(
                new ApiResponse<>(200, "Aggiornato", MapperUtils.toProgettoDTO(updated))
            );
        } catch(IllegalArgumentException e){
            /**
             * Se il progetto non esiste, restituisce 404
             */
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>(404, e.getMessage(), null));
        }
    }

    // ==========================================================================
    // DELETE - Eliminazione progetto
    // ==========================================================================

    /**
     * elimina - Elimina un progetto dal database
     * 
     * @param id ID del progetto da eliminare
     * @return ResponseEntity con status 200 o 404
     * 
     * @DeleteMapping - Mappa richieste DELETE su /api/progetti/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> elimina(@PathVariable Long id){
        try{
            progettoService.elimina(id);
            return ResponseEntity.ok(new ApiResponse<>(200, "Eliminato", null));
        } catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>(404, "Progetto non trovato", null));
        }
    }
}
