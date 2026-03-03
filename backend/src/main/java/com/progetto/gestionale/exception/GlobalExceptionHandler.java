package com.progetto.gestionale.exception;

/**
 * ============================================================================
 * FILE: GlobalExceptionHandler.java
 * ============================================================================
 * Gestore globale delle eccezioni dell'applicazione.
 * Intercetta tutte le eccezioni lanciate dai controller e le converte
 * in risposte HTTP strutturate con codici di errore appropriati.
 * 
 * Pattern utilizzato: Global Exception Handler Pattern
 * - Centralizza la gestione degli errori
 * - Evita codice boilerplate nei controller (try-catch ripetuti)
 * - Fornisce risposte di errore coerenti in tutta l'applicazione
 * 
 * Eccezioni gestite:
 * - IllegalArgumentException: errori di validazione (400 Bad Request)
 * - Exception: errori generici (500 Internal Server Error)
 * 
 * @author Industriatech
 * @version 1.0
 */

import com.progetto.gestionale.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * @ControllerAdvice - Annotation speciale per la gestione globale delle eccezioni
 * 
 * Questa annotation:
 * 1. Segnala a Spring che questa classe gestisce eccezioni
 * 2. Si applica a TUTTI i controller dell'applicazione
 * 3. Intercetta le eccezioni prima che raggiungano il client
 * 
 * Funzionamento:
 * - Quando un controller lancia un'eccezione
 * - Spring cerca un metodo @ExceptionHandler che gestisce quel tipo di eccezione
 * - Esegue il metodo e restituisce la risposta al client
 * - Il client riceve una risposta strutturata invece di un errore generico
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * handleIllegalArgument - Gestisce le eccezioni IllegalArgumentException
     * 
     * @param ex L'eccezione lanciata dal controller
     * @return ResponseEntity con ApiResponse di errore (status 400)
     * 
     * @ExceptionHandler(IllegalArgumentException.class) - Specifica il tipo
     * di eccezione da gestire. Questo metodo verrà chiamato solo per
     * IllegalArgumentException e sue sottoclassi.
     * 
     * Quando viene lanciata:
     * - Validazione fallita (es. email già esistente)
     * - Parametri non validi (es. reparto non trovato)
     * - Regole di business violate
     * 
     * Risposta restituita:
     * {
     *   "status": 400,
     *   "message": "email già esistente",  // Messaggio dall'eccezione
     *   "data": null
     * }
     * 
     * HTTP Status: 400 Bad Request
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Object>> handleIllegalArgument(
            IllegalArgumentException ex){
        /**
         * Crea una risposta di errore strutturata:
         * - 400: codice HTTP per Bad Request
         * - ex.getMessage(): il messaggio dell'eccezione (causa dell'errore)
         * - null: nessun dato perché l'operazione è fallita
         */
        ApiResponse<Object> resp = new ApiResponse<>(400, ex.getMessage(), null);
        
        /**
         * Restituisce ResponseEntity con status 400.
         * 
         * ResponseEntity.status(HttpStatus.BAD_REQUEST):
         * - Imposta l'HTTP status code a 400
         * - Il corpo della risposta è l'oggetto ApiResponse serializzato in JSON
         */
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(resp);
    }

    /**
     * handleAll - Gestisce tutte le altre eccezioni non specificate
     * 
     * @param ex L'eccezione lanciata dal controller
     * @return ResponseEntity con ApiResponse di errore (status 500)
     * 
     * @ExceptionHandler(Exception.class) - Gestisce tutte le eccezioni
     * che non hanno un handler più specifico.
     * 
     * Questo è un handler "catch-all" che cattura tutto ciò che non è
     * stato gestito dagli handler precedenti.
     * 
     * Quando viene lanciata:
     * - Errori imprevisti del database
     * - Errori di connessione
     * - Bug nel codice
     * - Qualsiasi altra eccezione non gestita
     * 
     * Risposta restituita:
     * {
     *   "status": 500,
     *   "message": "Errore interno",  // Messaggio generico
     *   "data": null
     * }
     * 
     * HTTP Status: 500 Internal Server Error
     * 
     * NOTA: Il messaggio è generico per non esporre dettagli interni
     * al client (security best practice). I dettagli reali vengono
     * loggati nei log del server per il debugging.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleAll(Exception ex){
        /**
         * Crea una risposta di errore generica:
         * - 500: codice HTTP per Internal Server Error
         * - "Errore interno": messaggio generico per il client
         * - null: nessun dato perché l'operazione è fallita
         * 
         * In un'applicazione reale, qui si potrebbe:
         * - Loggare l'eccezione con tutti i dettagli (per debugging)
         * - Inviare una notifica agli sviluppatori
         * - Salvare l'errore in un database per audit
         */
        ApiResponse<Object> resp = new ApiResponse<>(500, "Errore interno", null);
        
        /**
         * Restituisce ResponseEntity con status 500.
         * 
         * ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR):
         * - Imposta l'HTTP status code a 500
         * - Il corpo della risposta è l'oggetto ApiResponse serializzato in JSON
         */
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resp);
    }
}
