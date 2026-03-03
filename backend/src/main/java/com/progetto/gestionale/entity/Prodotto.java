package com.progetto.gestionale.entity;

/**
 * ============================================================================
 * FILE: Prodotto.java
 * ============================================================================
 * Entity class che rappresenta la tabella "prodotti" nel database.
 * Ogni istanza di questa classe corrisponde a una riga della tabella.
 * 
 * Campi del prodotto:
 * - id: identificativo univoco (auto-generato)
 * - titolo: nome del prodotto
 * - descrizione: descrizione testuale
 * - urlImmagine: URL dell'immagine del prodotto
 * - prezzo: prezzo di vendita in euro
 * - disponibile: stato di disponibilità (booleano)
 * - quantitaMagazzino: quantità disponibile in magazzino
 * - dataCreazione, dataUltimoAggiornamento: timestamp automatici
 * 
 * @author Industriatech
 * @version 1.0
 */

import java.time.LocalDateTime;

import jakarta.persistence.*;

/**
 * @Entity - Indica a JPA/Hibernate che questa classe è un'entità
 * 
 * JPA creerà una tabella nel database con nome "prodotti"
 * e colonne corrispondenti ai campi della classe.
 */
@Entity

/**
 * @Table(name = "prodotti") - Specifica il nome della tabella
 * 
 * Per convenzione JPA userebbe il nome della classe (Prodotto),
 * ma con @Table possiamo specificare un nome personalizzato.
 */
@Table(name = "prodotti")
public class Prodotto {
    
    /**
     * ==========================================================================
     * CAMPI DELL'ENTITÀ
     * ==========================================================================
     * Questi campi definiscono le colonne della tabella "prodotti".
     * Ogni campo diventa una colonna nel database.
     */

    /**
     * @Id - Indica che questo campo è la chiave primaria
     * 
     * La chiave primaria identifica univocamente ogni prodotto.
     */
    @Id
    
    /**
     * @GeneratedValue(strategy = GenerationType.IDENTITY)
     * 
     * Il database genera automaticamente l'ID incrementale.
     * Corrisponde ad AUTO_INCREMENT in MySQL/MariaDB.
     */
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * titolo - Nome del prodotto
     * 
     * Esempi: "Laptop Pro 15", "Mouse Wireless", ecc.
     * Campo utilizzato come nome visualizzato del prodotto.
     */
    private String titolo;

    /**
     * descrizione - Descrizione dettagliata del prodotto
     * 
     * Campo testuale opzionale per specificare caratteristiche,
     * specifiche tecniche, o altre informazioni sul prodotto.
     */
    private String descrizione;

    /**
     * urlImmagine - URL dell'immagine del prodotto
     * 
     * Può essere un URL assoluto (https://...) o relativo.
     * Se vuoto, nel frontend viene mostrata un'immagine placeholder.
     */
    private String urlImmagine;

    /**
     * prezzo - Prezzo di vendita del prodotto in euro
     * 
     * Tipo Double per gestire i decimali (es. 19.99).
     * Utilizzato per calcoli monetari nel frontend.
     */
    private Double prezzo;

    /**
     * disponibile - Stato di disponibilità del prodotto
     * 
     * true: il prodotto è disponibile per la vendita
     * false: il prodotto non è disponibile (esaurito, fuori produzione)
     * 
     * Nel frontend viene visualizzato come badge verde/rosso.
     */
    private Boolean disponibile;

    /**
     * quantitaMagazzino - Quantità di prodotti disponibili in magazzino
     * 
     * Tipo Long per gestire grandi quantità.
     * Utile per il controllo dell'inventario e delle scorte.
     */
    private Long quantitaMagazzino;

    /**
     * dataCreazione - Timestamp di creazione del record
     * 
     * Viene impostato automaticamente quando il prodotto
     * viene inserito per la prima volta nel database.
     */
    private LocalDateTime dataCreazione;

    /**
     * dataUltimoAggiornamento - Timestamp dell'ultimo aggiornamento
     * 
     * Viene aggiornato ogni volta che il prodotto viene modificato.
     * Utile per tracciare quando è stato modificato l'ultimo volta.
     */
    private LocalDateTime dataUltimoAggiornamento;


    /**
     * ==========================================================================
     * CALLBACK DEL CICLO DI VITA
     * ==========================================================================
     * Questi metodi vengono chiamati automaticamente da JPA/Hibernate
     * in specifici momenti del ciclo di vita dell'entità.
     */

    /**
     * @PrePersist - Callback eseguito PRIMA del salvataggio (INSERT)
     * 
     * Questo metodo viene chiamato automaticamente da JPA
     * prima di inserire un nuovo record nel database.
     * 
     * Imposta entrambi i timestamp al momento corrente.
     * 
     * protected: visibile solo alle sottoclassi e allo stesso package
     */
    @PrePersist
    protected void onCreate() {
        dataCreazione = LocalDateTime.now();
        dataUltimoAggiornamento = LocalDateTime.now();
    }

    /**
     * @PreUpdate - Callback eseguito PRIMA dell'aggiornamento (UPDATE)
     * 
     * Questo metodo viene chiamato automaticamente da JPA
     * prima di aggiornare un record esistente.
     * 
     * Aggiorna solo il timestamp di ultimo aggiornamento.
     */
    @PreUpdate
    protected void onUpdate() {
        dataUltimoAggiornamento = LocalDateTime.now();
    }


    /**
     * ==========================================================================
     * COSTRUTTORI
     * ==========================================================================
     * I costruttori sono utilizzati per creare istanze dell'entità.
     */

    /**
     * Costruttore vuoto (no-args constructor)
     * 
     * JPA richiede OBBLIGATORIAMENTE un costruttore vuoto per:
     * 1. Creare istanze dell'entità tramite reflection
     * 2. Popolare i campi con i dati letti dal database
     * 
     * Senza questo costruttore, JPA non può funzionare correttamente.
     */
   public Prodotto() {
   }

    /**
     * Costruttore completo (full-args constructor)
     * 
     * Utilizzato dal codice applicativo per creare nuovi prodotti
     * con tutti i campi già inizializzati.
     * 
     * @param titolo Nome del prodotto
     * @param descrizione Descrizione del prodotto
     * @param urlImmagine URL dell'immagine
     * @param prezzo Prezzo di vendita
     * @param disponibile Stato di disponibilità
     * @param quantitaMagazzino Quantità in magazzino
     * @param dataCreazione Data di creazione
     * @param dataUltimoAggiornamento Data di ultimo aggiornamento
     */
    public Prodotto(
        String titolo,
        String descrizione,
        String urlImmagine,
        Double prezzo,
        Boolean disponibile,
        Long quantitaMagazzino,
        LocalDateTime dataCreazione,
        LocalDateTime dataUltimoAggiornamento)
    {
        this.titolo = titolo;
        this.descrizione = descrizione;
        this.urlImmagine = urlImmagine;
        this.prezzo = prezzo;
        this.disponibile = disponibile;
        this.quantitaMagazzino = quantitaMagazzino;
        this.dataCreazione = dataCreazione;
        this.dataUltimoAggiornamento = dataUltimoAggiornamento;
    }


    /**
     * ==========================================================================
     * GETTER E SETTER
     * ==========================================================================
     * I getter e setter sono necessari per:
     * 1. Hibernate: accedere ai campi durante le operazioni DB
     * 2. Incapsulamento: controllare l'accesso ai dati
     * 
     * NOTA: Con Lombok si potrebbe usare @Data per generarli
     * automaticamente, ma qui sono scritti esplicitamente.
     */

    // --- GETTER per la chiave primaria ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // --- GETTER e SETTER per il titolo ---
    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    // --- GETTER e SETTER per la descrizione ---
    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    // --- GETTER e SETTER per l'URL immagine ---
    public String getUrlImmagine() {
        return urlImmagine;
    }

    public void setUrlImmagine(String urlImmagine) {
        this.urlImmagine = urlImmagine;
    }

    // --- GETTER e SETTER per il prezzo ---
    public Double getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(Double prezzo) {
        this.prezzo = prezzo;
    }

    // --- GETTER e SETTER per la disponibilità ---
    public Boolean getDisponibile() {
        return disponibile;
    }

    public void setDisponibile(Boolean disponibile) {
        this.disponibile = disponibile;
    }

    // --- GETTER e SETTER per la quantità in magazzino ---
    public Long getQuantitaMagazzino() {
        return quantitaMagazzino;
    }

    public void setQuantitaMagazzino(Long quantitaMagazzino) {
        this.quantitaMagazzino = quantitaMagazzino;
    }

    // --- GETTER e SETTER per i timestamp ---
    public LocalDateTime getDataCreazione() {
        return dataCreazione;
    }

    public void setDataCreazione(LocalDateTime dataCreazione) {
        this.dataCreazione = dataCreazione;
    }

    public LocalDateTime getDataUltimoAggiornamento() {
        return dataUltimoAggiornamento;
    }

    public void setDataUltimoAggiornamento(LocalDateTime dataUltimoAggiornamento) {
        this.dataUltimoAggiornamento = dataUltimoAggiornamento;
    }
}
