package com.progetto.gestionale.controller;

/**
 * ============================================================================
 * FILE: DipendenteController.java
 * ============================================================================
 * Controller REST per la gestione delle API dei Dipendenti.
 * Espone gli endpoint HTTP per operazioni CRUD sui dipendenti.
 * 
 * Endpoint esposti:
 * - POST   /api/dipendenti          - Crea nuovo dipendente
 * - GET    /api/dipendenti          - Ottieni tutti i dipendenti
 * - GET    /api/dipendenti/{id}     - Ottieni dipendente per ID
 * - GET    /api/dipendenti/search   - Ricerca dipendenti (email, ruolo, stipendio)
 * - PUT    /api/dipendenti/{id}     - Aggiorna dipendente
 * - DELETE /api/dipendenti/{id}     - Elimina dipendente
 * 
 * @author Industriatech
 * @version 1.0
 */

import com.progetto.gestionale.dto.DipendenteDTO;
import com.progetto.gestionale.entity.Dipendente;
import com.progetto.gestionale.entity.Reparto;
import com.progetto.gestionale.response.ApiResponse;
import com.progetto.gestionale.service.DipendenteService;
import com.progetto.gestionale.service.RepartoService;
import com.progetto.gestionale.util.MapperUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @RestController - Combina @Controller e @ResponseBody
 * 
 * Indica a Spring che:
 * 1. Questa classe gestisce richieste HTTP (controller)
 * 2. I return values sono serializzati automaticamente in JSON
 * 
 * Ogni metodo restituirà JSON invece di una vista HTML.
 */
@RestController

/**
 * @RequestMapping("/api/dipendenti") - Path base per tutti gli endpoint
 * 
 * Tutti i metodi di questa classe risponderanno a URL che iniziano con:
 * http://localhost:8081/api/dipendenti/...
 */
@RequestMapping("/api/dipendenti")
public class DipendenteController {

    /**
     * dipendenteService - Service per la logica di business dei dipendenti
     * 
     * Iniettato automaticamente da Spring tramite constructor injection.
     * Contiene la logica per operare sul database.
     */
    private final DipendenteService dipendenteService;
    
    /**
     * repartoService - Service per la gestione dei reparti
     * 
     * Necessario per associare un dipendente a un reparto esistente.
     */
    private final RepartoService repartoService;

    /**
     * Costruttore con injection delle dipendenze
     * 
     * @param dipendenteService Service per operazioni sui dipendenti
     * @param repartoService Service per operazioni sui reparti
     * 
     * Spring inietta automaticamente le implementazioni corrette
     * quando crea il bean di questo controller.
     */
    public DipendenteController(DipendenteService dipendenteService, RepartoService repartoService) {
        this.dipendenteService = dipendenteService;
        this.repartoService = repartoService;
    }

    // ==========================================================================
    // CREATE - Creazione nuovo dipendente
    // ==========================================================================

    /**
     * creaDipendente - Crea un nuovo dipendente
     * 
     * @param dto Oggetto DipendenteDTO ricevuto nel body della richiesta JSON
     * @return ResponseEntity con il dipendente creato e status 201 (Created)
     * 
     * @PostMapping - Mappa richieste POST su /api/dipendenti
     * @RequestBody - Deserializza il JSON ricevuto in oggetto DipendenteDTO
     * 
     * Logica:
     * 1. Converte DTO in Entity (MapperUtils)
     * 2. Se presente repartoId, recupera il reparto dal database
     * 3. Salva il dipendente tramite il service
     * 4. Restituisce il DTO del dipendente creato
     */
    @PostMapping
    public ResponseEntity<ApiResponse<DipendenteDTO>> creaDipendente(@RequestBody DipendenteDTO dto){
        try{
            /**
             * MapperUtils.toDipendenteEntity - Converte DTO in Entity
             * 
             * Il DTO è usato per lo scambio dati col client,
             * l'Entity è usata per la persistenza su database.
             */
            Dipendente entity = MapperUtils.toDipendenteEntity(dto);
            
            /**
             * Se il dipendente ha un reparto associato:
             * 1. Recupera il reparto dal database tramite ID
             * 2. Se non trovato, lancia IllegalArgumentException (400 Bad Request)
             * 3. Associa il reparto al dipendente
             */
            if(dto.getRepartoId() != null){
                Reparto reparto = repartoService.trovaPerId(dto.getRepartoId())
                        .orElseThrow(() -> new IllegalArgumentException("Reparto non trovato"));
                entity.setReparto(reparto);
            }
            
            /**
             * Salva il dipendente nel database
             * Il service gestisce la transazione e la persistenza
             */
            Dipendente saved = dipendenteService.creaDipendente(entity);
            
            /**
             * Restituisce risposta HTTP 201 (Created) con:
             * - status: 201
             * - message: "Creato"
             * - data: DipendenteDTO del dipendente appena creato
             */
            return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>(201, "Creato", MapperUtils.toDipendenteDTO(saved))
            );
        } catch(IllegalArgumentException e){
            /**
             * Se errore di validazione, restituisce 400 (Bad Request)
             */
            return ResponseEntity.badRequest().body(
                new ApiResponse<>(400, e.getMessage(), null)
            );
        }
    }

    // ==========================================================================
    // READ - Lettura dipendenti
    // ==========================================================================

    /**
     * trovaTutti - Recupera tutti i dipendenti
     * 
     * @return ResponseEntity con lista di DipendenteDTO e status 200 (OK)
     * 
     * @GetMapping - Mappa richieste GET su /api/dipendenti
     * 
     * Converte la lista di Entity in lista di DTO per la risposta.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<DipendenteDTO>>> trovaTutti(){
        /**
         * Stream API per convertire lista Entity in lista DTO
         * 
         * .stream() - Crea uno stream dalla lista
         * .map() - Applica la conversione a ogni elemento
         * .collect() - Raccoglie i risultati in una nuova lista
         */
        List<DipendenteDTO> dtos = dipendenteService.trovaTutti()
                .stream()
                .map(MapperUtils::toDipendenteDTO)
                .collect(Collectors.toList());
        
        /**
         * Restituisce HTTP 200 con lista di dipendenti
         */
        return ResponseEntity.ok(new ApiResponse<>(200, "OK", dtos));
    }

    /**
     * trovaPerId - Recupera un dipendente per ID
     * 
     * @param id ID del dipendente (estratto dall'URL)
     * @return ResponseEntity con DipendenteDTO o 404 se non trovato
     * 
     * @GetMapping("/{id}") - Mappa GET su /api/dipendenti/{id}
     * @PathVariable - Estrae il valore {id} dall'URL
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DipendenteDTO>> trovaPerId(@PathVariable Long id){
        /**
         * Optional.orElseGet - Gestisce presenza/assenza del dipendente
         * 
         * Se presente: restituisce 200 con il DTO
         * Se assente: restituisce 404 con messaggio di errore
         */
        return dipendenteService.trovaPerId(id)
                .map(d -> ResponseEntity.ok(
                    new ApiResponse<>(200, "OK", MapperUtils.toDipendenteDTO(d))
                ))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(404, "Dipendente non trovato", null))
                );
    }

    // ==========================================================================
    // SEARCH - Ricerca dipendenti
    // ==========================================================================

    /**
     * trovaPerEmail - Cerca un dipendente per email
     * 
     * @param email Parametro della query string (?email=mario.rossi@azienda.it)
     * @return ResponseEntity con DipendenteDTO o 404
     * 
     * @GetMapping("/search/by-email") - Endpoint di ricerca per email
     * @RequestParam - Estrae il parametro dalla query string
     */
    @GetMapping("/search/by-email")
    public ResponseEntity<ApiResponse<DipendenteDTO>> trovaPerEmail(
            @RequestParam String email){
        return dipendenteService.trovaPerEmail(email)
                .map(d -> ResponseEntity.ok(
                    new ApiResponse<>(200, "OK", MapperUtils.toDipendenteDTO(d))
                ))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(404, "Dipendente non trovato", null))
                );
    }

    /**
     * trovaPerRuolo - Cerca dipendenti per ruolo
     * 
     * @param ruolo Ruolo da cercare (es. "Sviluppatore")
     * @return Lista di DipendenteDTO con quel ruolo
     * 
     * Utile per filtrare dipendenti per categoria professionale.
     */
    @GetMapping("/search/by-ruolo")
    public ResponseEntity<ApiResponse<List<DipendenteDTO>>> trovaPerRuolo(
            @RequestParam String ruolo){
        List<DipendenteDTO> dtos = dipendenteService.trovaPerRuolo(ruolo)
                .stream()
                .map(MapperUtils::toDipendenteDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(new ApiResponse<>(200, "OK", dtos));
    }

    /**
     * trovaPerStipendio - Cerca dipendenti con stipendio maggiore di...
     * 
     * @param min Stipendio minimo di ricerca
     * @return Lista di DipendenteDTO con stipendio > min
     * 
     * Utile per analisi retributive o filtraggio avanzato.
     */
    @GetMapping("/search/by-stipendio")
    public ResponseEntity<ApiResponse<List<DipendenteDTO>>> trovaPerStipendio(
            @RequestParam double min){
        List<DipendenteDTO> dtos = dipendenteService.trovaConStipendioMaggioreDi(min)
                .stream()
                .map(MapperUtils::toDipendenteDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(new ApiResponse<>(200, "OK", dtos));
    }

    // ==========================================================================
    // UPDATE - Aggiornamento dipendente
    // ==========================================================================

    /**
     * aggiornaDipendente - Aggiorna un dipendente esistente
     * 
     * @param id ID del dipendente da aggiornare
     * @param dto Nuovi dati del dipendente
     * @return ResponseEntity con dipendente aggiornato o 404
     * 
     * @PutMapping - Mappa richieste PUT su /api/dipendenti/{id}
     * 
     * Logica simile a creaDipendente, ma aggiorna invece di creare.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DipendenteDTO>> aggiornaDipendente(
            @PathVariable Long id, 
            @RequestBody DipendenteDTO dto){
        try{
            Dipendente entity = MapperUtils.toDipendenteEntity(dto);
            if(dto.getRepartoId() != null){
                Reparto reparto = repartoService.trovaPerId(dto.getRepartoId())
                        .orElseThrow(() -> new IllegalArgumentException("Reparto non trovato"));
                entity.setReparto(reparto);
            }
            Dipendente updated = dipendenteService.aggiornaDipendente(id, entity);
            return ResponseEntity.ok(
                new ApiResponse<>(200, "Aggiornato", MapperUtils.toDipendenteDTO(updated))
            );
        } catch(IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>(404, e.getMessage(), null));
        }
    }

    // ==========================================================================
    // DELETE - Eliminazione dipendente
    // ==========================================================================

    /**
     * elimina - Elimina un dipendente
     * 
     * @param id ID del dipendente da eliminare
     * @return ResponseEntity con status 200 o 404
     * 
     * @DeleteMapping - Mappa richieste DELETE su /api/dipendenti/{id}
     * 
     * Se il dipendente non esiste, restituisce 404.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> elimina(@PathVariable Long id){
        try{
            dipendenteService.elimina(id);
            return ResponseEntity.ok(new ApiResponse<>(200, "Eliminato", null));
        } catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>(404, "Dipendente non trovato", null));
        }
    }
}
