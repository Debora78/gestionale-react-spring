package com.progetto.gestionale.dto;

/**
 * ============================================================================
 * FILE: ProdottoDTO.java
 * ============================================================================
 * Data Transfer Object (DTO) per il trasferimento dati dei Prodotti.
 * Questa classe viene usata per scambiare dati tra frontend e backend,
 * senza esporre direttamente l'entità JPA.
 * 
 * Campi del prodotto:
 * - Tutti i campi dell'entità Prodotto sono presenti nel DTO
 * - Inclusi i timestamp di creazione e aggiornamento
 * - Nessuna relazione con altre entità (il prodotto è autonomo)
 * 
 * @author Industriatech
 * @version 1.0
 */

import java.time.LocalDateTime;

/**
 * Classe DTO per il trasferimento dati dei prodotti.
 * 
 * I campi sono gli stessi dell'entità Prodotto, ma:
 * - Non ci sono annotazioni JPA (@Entity, @Column, ecc.)
 * - La classe è "pura": solo dati, nessuna logica di business
 * - Serializzabile in JSON per le API REST
 */
public class ProdottoDTO {

    /**
     * id - Identificativo univoco del prodotto
     * 
     * Tipo Long per supportare grandi quantità di record.
     * Generato automaticamente dal database (auto-increment).
     * 
     * Nel frontend, questo campo è usato per:
     * - Identificare il prodotto nelle operazioni di modifica
     * - Chiave per le liste React (key={prodotto.id})
     * - Costruire URL per operazioni specifiche (/api/prodotti/{id})
     */
    private Long id;

    /**
     * titolo - Nome del prodotto
     * 
     * Campo obbligatorio per la creazione.
     * Visualizzato come titolo principale nella tabella prodotti.
     */
    private String titolo;

    /**
     * descrizione - Descrizione dettagliata del prodotto
     * 
     * Campo opzionale (può essere null o vuoto).
     * Visualizzato nella colonna "Descrizione" della tabella.
     * Se vuoto, il frontend mostra "-".
     */
    private String descrizione;

    /**
     * urlImmagine - URL dell'immagine del prodotto
     * 
     * Campo opzionale. Se presente, il frontend mostra l'immagine
     * nella colonna "Immagine" della tabella.
     * 
     * Se l'immagine non è disponibile (errore di caricamento),
     * il frontend mostra un placeholder "No Img".
     */
    private String urlImmagine;

    /**
     * prezzo - Prezzo di vendita del prodotto in euro
     * 
     * Tipo Double per gestire i decimali (es. 19.99).
     * Campo obbligatorio per la creazione.
     * 
     * Nel frontend viene formattato come: € {prezzo.toFixed(2)}
     */
    private Double prezzo;

    /**
     * disponibile - Stato di disponibilità del prodotto
     * 
     * true: il prodotto è disponibile (badge verde "✓ Disponibile")
     * false: il prodotto non è disponibile (badge rosso "✗ Non disp.")
     * 
     * Campo obbligatorio, default: true
     */
    private Boolean disponibile;

    /**
     * quantitaMagazzino - Quantità di prodotti disponibili in magazzino
     * 
     * Tipo Long per gestire grandi quantità.
     * Campo obbligatorio per la creazione.
     * 
     * Utile per il controllo dell'inventario e delle scorte.
     */
    private Long quantitaMagazzino;

    /**
     * dataCreazione - Timestamp di creazione del record
     * 
     * Impostato automaticamente dal backend quando il prodotto
     * viene creato (annotazione @PrePersist nell'entity).
     * 
     * Campo di sola lettura: il client non può modificarlo.
     */
    private LocalDateTime dataCreazione;

    /**
     * dataUltimoAggiornamento - Timestamp dell'ultimo aggiornamento
     * 
     * Aggiornato automaticamente dal backend ogni volta che
     * il prodotto viene modificato (annotazione @PreUpdate).
     * 
     * Campo di sola lettura: il client non può modificarlo.
     */
    private LocalDateTime dataUltimoAggiornamento;


    // ==========================================================================
    // GETTER - Metodi per leggere i valori dei campi
    // ==========================================================================
    // Jackson (libreria di serializzazione JSON) usa i getter per:
    // - Leggere i valori dei campi quando serializza l'oggetto in JSON
    // - Inviare i dati al client come risposta HTTP

    public Long getId() {
        return id;
    }

    public String getTitolo() {
        return titolo;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public String getUrlImmagine() {
        return urlImmagine;
    }

    public Double getPrezzo() {
        return prezzo;
    }

    public Boolean getDisponibile() {
        return disponibile;
    }

    public Long getQuantitaMagazzino() {
        return quantitaMagazzino;
    }

    public LocalDateTime getDataCreazione() {
        return dataCreazione;
    }

    public LocalDateTime getDataUltimoAggiornamento() {
        return dataUltimoAggiornamento;
    }

    // ==========================================================================
    // SETTER - Metodi per modificare i valori dei campi
    // ==========================================================================
    // Jackson usa i setter per:
    // - Impostare i valori quando deserializza il JSON ricevuto dal client
    // - Popolare l'oggetto DTO con i dati della richiesta HTTP

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public void setUrlImmagine(String urlImmagine) {
        this.urlImmagine = urlImmagine;
    }

    public void setPrezzo(Double prezzo) {
        this.prezzo = prezzo;
    }

    public void setDisponibile(Boolean disponibile) {
        this.disponibile = disponibile;
    }

    public void setQuantitaMagazzino(Long quantitaMagazzino) {
        this.quantitaMagazzino = quantitaMagazzino;
    }

    public void setDataCreazione(LocalDateTime dataCreazione) {
        this.dataCreazione = dataCreazione;
    }

    public void setDataUltimoAggiornamento(LocalDateTime dataUltimoAggiornamento) {
        this.dataUltimoAggiornamento = dataUltimoAggiornamento;
    }
}
