package com.progetto.gestionale.response;

/**
 * ============================================================================
 * FILE: ApiResponse.java
 * ============================================================================
 * Classe generica per le risposte delle API REST.
 * Incapsula la struttura standard delle risposte HTTP inviate dal backend.
 * 
 * Pattern utilizzato: Response Wrapper Pattern
 * - Fornisce una struttura coerente per tutte le risposte API
 * - Include metadati (status, message) insieme ai dati
 * - Facilita la gestione degli errori nel frontend
 * 
 * Struttura della risposta:
 * {
 *   "status": 200,           // Codice di stato HTTP
 *   "message": "OK",         // Messaggio descrittivo
 *   "data": { ... }          // Dati effettivi (DTO, lista, o null)
 * }
 * 
 * @author Industriatech
 * @version 1.0
 * 
 * @param <T> Tipo generico dei dati (DTO, List<DTO>, Void)
 */

/**
 * Classe generica ApiResponse<T>
 * 
 * Il tipo generico <T> permette di usare questa classe con diversi
 * tipi di dati:
 * 
 * - ApiResponse<DipendenteDTO>: singolo dipendente
 * - ApiResponse<List<DipendenteDTO>>: lista di dipendenti
 * - ApiResponse<Void>: nessuna risposta body (solo status/message)
 * 
 * Esempi di utilizzo nei controller:
 * 
 * 1. Ritorno singolo oggetto:
 *    return ResponseEntity.ok(new ApiResponse<>(200, "OK", dipendenteDTO));
 * 
 * 2. Ritorno lista:
 *    return ResponseEntity.ok(new ApiResponse<>(200, "OK", listaDipendenti));
 * 
 * 3. Ritorno vuoto (delete):
 *    return ResponseEntity.ok(new ApiResponse<>(200, "Eliminato", null));
 */
public class ApiResponse<T> {

    /**
     * status - Codice di stato HTTP della risposta
     * 
     * Codici comuni:
     * - 200: OK (operazione riuscita)
     * - 201: Created (risorsa creata con successo)
     * - 400: Bad Request (richiesta non valida)
     * - 404: Not Found (risorsa non trovata)
     * - 500: Internal Server Error (errore del server)
     * 
     * Questo codice è ridondante rispetto all'HTTP status code,
     * ma è utile per il client che può leggerlo direttamente dal JSON.
     */
    private int status;

    /**
     * message - Messaggio descrittivo del risultato
     * 
     * Esempi:
     * - "OK": operazione riuscita
     * - "Creato": risorsa creata
     * - "Eliminato": risorsa eliminata
     * - "Dipendente non trovato": errore specifico
     * - "Errore interno": errore generico del server
     * 
     * Il frontend può usare questo messaggio per:
     * - Mostrare notifiche all'utente (toast/alert)
     * - Loggare errori per debugging
     * - Tradurre in lingua dell'utente
     */
    private String message;

    /**
     * data - Dati effettivi della risposta
     * 
     * Il tipo dipende dal contesto:
     * - Singolo DTO: DipendenteDTO, ProdottoDTO, ecc.
     * - Lista: List<DipendenteDTO>, List<ProdottoDTO>, ecc.
     * - Null: per operazioni delete o errori
     * 
     * Il frontend estrae questo campo per usare i dati:
     * const dipendenti = response.data.data;  // Secondo "data" è il campo
     */
    private T data;

    /**
     * Costruttore completo
     * 
     * @param status Codice di stato HTTP
     * @param message Messaggio descrittivo
     * @param data Dati della risposta (può essere null)
     * 
     * Tutti i campi sono final e immutabili dopo la costruzione.
     * Questa è una best practice per oggetti di trasferimento dati.
     */
    public ApiResponse(int status, String message, T data) {
        this.status = status;
        this.message = message;
        this.data = data;
    }

    // ==========================================================================
    // GETTER - Metodi per leggere i valori dei campi
    // ==========================================================================
    // Jackson usa i getter per serializzare l'oggetto in JSON.

    /**
     * getStatus - Ottiene il codice di stato HTTP
     * @return Codice numerico dello status (200, 201, 400, ecc.)
     */
    public int getStatus() {
        return status;
    }

    /**
     * getMessage - Ottiene il messaggio descrittivo
     * @return Messaggio testuale del risultato
     */
    public String getMessage() {
        return message;
    }

    /**
     * getData - Ottiene i dati della risposta
     * @return Oggetto di tipo T con i dati effettivi
     */
    public T getData() {
        return data;
    }

    // ==========================================================================
    // SETTER - Metodi per modificare i valori dei campi
    // ==========================================================================
    // Jackson usa i setter per deserializzare il JSON in oggetto.
    // Anche se i campi sono idealmente immutabili, Jackson richiede i setter.

    public void setStatus(int status) {
        this.status = status;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setData(T data) {
        this.data = data;
    }
}
