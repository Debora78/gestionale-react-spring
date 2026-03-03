package com.progetto.gestionale.dto;

/**
 * ============================================================================
 * FILE: DipendenteDTO.java
 * ============================================================================
 * Data Transfer Object (DTO) per il trasferimento dati dei Dipendenti.
 * Questa classe viene usata per scambiare dati tra frontend e backend,
 * senza esporre direttamente l'entità JPA.
 * 
 * Differenza tra Entity e DTO:
 * - Entity: usata per la persistenza su database (con annotazioni JPA)
 * - DTO: usata per il trasferimento dati via API (senza annotazioni JPA)
 * 
 * Vantaggi dell'uso dei DTO:
 * - Disaccoppiamento: il client non conosce la struttura del database
 * - Sicurezza: non espongo dati sensibili dell'entità
 * - Flessibilità: posso cambiare l'entity senza influenzare il client
 * - Performance: posso selezionare solo i campi necessari
 * 
 * @author Industriatech
 * @version 1.0
 */

import java.time.LocalDate;

/**
 * Classe DTO per il trasferimento dati dei dipendenti.
 * 
 * I campi sono gli stessi dell'entità Dipendente, ma:
 * - Non ci sono annotazioni JPA (@Entity, @Column, ecc.)
 * - Il reparto è rappresentato solo dall'ID (non dall'oggetto completo)
 * - I timestamp di creazione/aggiornamento potrebbero essere omessi
 */
public class DipendenteDTO {

    /**
     * id - Identificativo univoco del dipendente
     * 
     * Tipo Long per supportare grandi quantità di record.
     * Generato automaticamente dal database (auto-increment).
     */
    private Long id;

    /**
     * nome - Nome del dipendente
     * 
     * Campo obbligatorio per la creazione.
     */
    private String nome;

    /**
     * cognome - Cognome del dipendente
     * 
     * Campo obbligatorio per la creazione.
     */
    private String cognome;

    /**
     * email - Indirizzo email del dipendente
     * 
     * Campo obbligatorio e unico nel database.
     * Formato validato: nome@dominio.com
     */
    private String email;

    /**
     * ruolo - Ruolo aziendale del dipendente
     * 
     * Esempi: "Sviluppatore", "Manager", "HR", "Analista"
     * Campo opzionale (può essere null o vuoto).
     */
    private String ruolo;

    /**
     * stipendio - Retribuzione mensile in euro
     * 
     * Tipo double per gestire valori decimali.
     * Campo obbligatorio per la creazione.
     */
    private double stipendio;

    /**
     * dataAssunzione - Data di assunzione del dipendente
     * 
     * Formato: YYYY-MM-DD (es. "2024-01-15")
     * Tipo LocalDate per rappresentare una data senza ora.
     */
    private LocalDate dataAssunzione;

    /**
     * repartoId - ID del reparto di appartenenza
     * 
     * IMPORTANTE: Non uso l'oggetto Reparto completo, ma solo il suo ID.
     * 
     * Motivazione (coupling/basso accoppiamento):
     * - Se esponessi l'oggetto Reparto completo, il client riceverebbe
     *   tutti i dati del reparto (nome, descrizione, dipendenti, ecc.)
     * - Questo creerebbe un forte accoppiamento tra client e struttura
     *   del database
     * - Inviando solo l'ID, il client può fare una chiamata separata
     *   se vuole i dettagli del reparto
     * 
     * Coupling (accoppiamento): grado di dipendenza tra componenti software.
     * Basso coupling è preferibile perché:
     * - Maggiore flessibilità nei cambiamenti
     * - Minore impatto delle modifiche
     * - Migliore manutenibilità del codice
     */
    private Long repartoId;


    // ==========================================================================
    // GETTER - Metodi per leggere i valori dei campi
    // ==========================================================================
    // I getter sono usati da:
    // - Jackson (libreria di serializzazione JSON) per convertire
    //   l'oggetto in JSON quando si invia una risposta al client
    // - MapperUtils per convertire DTO in Entity

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public String getEmail() {
        return email;
    }

    public String getRuolo() {
        return ruolo;
    }

    public double getStipendio() {
        return stipendio;
    }

    public LocalDate getDataAssunzione() {
        return dataAssunzione;
    }

    public Long getRepartoId() {
        return repartoId;
    }

    // ==========================================================================
    // SETTER - Metodi per modificare i valori dei campi
    // ==========================================================================
    // I setter sono usati da:
    // - Jackson per deserializzare il JSON ricevuto dal client
    //   e popolare l'oggetto DTO
    // - MapperUtils per convertire Entity in DTO

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setRuolo(String ruolo) {
        this.ruolo = ruolo;
    }

    public void setStipendio(double stipendio) {
        this.stipendio = stipendio;
    }

    public void setDataAssunzione(LocalDate dataAssunzione) {
        this.dataAssunzione = dataAssunzione;
    }

    /**
     * setRepartoId - Imposta l'ID del reparto
     * 
     * @param repartoId ID numerico del reparto
     * 
     * Questo metodo è usato quando:
     * 1. Il client invia un nuovo dipendente con un reparto associato
     * 2. MapperUtils converte un'entity in DTO e estrae solo l'ID
     */
    public void setRepartoId(Long repartoId) {
        this.repartoId = repartoId;
    }
}
