package com.progetto.gestionale.entity;

/**
 * ============================================================================
 * FILE: Dipendente.java
 * ============================================================================
 * Entity class che rappresenta la tabella "dipendenti" nel database.
 * Ogni istanza di questa classe corrisponde a una riga della tabella.
 * 
 * Campi del dipendente:
 * - id: identificativo univoco (auto-generato)
 * - nome, cognome, email: dati anagrafici
 * - ruolo: posizione aziendale
 * - stipendio: retribuzione mensile
 * - dataAssunzione: data di ingresso in azienda
 * - reparto: relazione molti-a-uno con Reparto
 * - dataCreazione, dataUltimoAggiornamento: timestamp automatici
 * 
 * @author Industriatech
 * @version 1.0
 */

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @Entity - Indica a JPA/Hibernate che questa classe è un'entità
 * 
 * JPA creerà una tabella nel database con nome "dipendenti"
 * e colonne corrispondenti ai campi della classe.
 */
@Entity

/**
 * @Table(name = "dipendenti") - Specifica il nome della tabella
 * 
 * Per convenzione JPA userebbe il nome della classe (Dipendente),
 * ma con @Table possiamo specificare un nome personalizzato.
 */
@Table(name = "dipendenti")
public class Dipendente {
    
    /**
     * @Id - Indica che questo campo è la chiave primaria
     * 
     * La chiave primaria identifica univocamente ogni dipendente.
     */
    @Id
    
    /**
     * @GeneratedValue(strategy = GenerationType.IDENTITY)
     * 
     * Il database genera automaticamente l'ID incrementale.
     * Corrisponde ad AUTO_INCREMENT in MySQL/MariaDB.
     * 
     * Strategy.IDENTITY: usa la colonna identity/auto_increment del DB.
     */
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * @NotBlank - Validazione: il campo non può essere vuoto o null
     * 
     * Usato da Spring Validation per validare i dati in ingresso.
     * Se il nome è vuoto, la richiesta viene rifiutata.
     */
    @NotBlank
    private String nome;

    /**
     * @NotBlank - Cognome obbligatorio
     */
    @NotBlank
    private String cognome;

    /**
     * @Email - Validazione: il campo deve essere un'email valida
     * 
     * Controlla il formato dell'email (es. nome@dominio.com).
     */
    @Email
    
    /**
     * @Column(unique = true) - Vincolo di unicità sul database
     * 
     * Non possono esistere due dipendenti con la stessa email.
     * Il database crea un indice unique su questa colonna.
     */
    @Column(unique = true)
    private String email;

    /**
     * ruolo - Posizione aziendale del dipendente
     * 
     * Esempi: "Sviluppatore", "Manager", "HR", ecc.
     * Campo opzionale (può essere null).
     */
    private String ruolo;

    /**
     * @Positive - Validazione: il valore deve essere positivo (> 0)
     * 
     * Lo stipendio non può essere negativo o zero.
     */
    @Positive
    private double stipendio;

    /**
     * dataAssunzione - Data di assunzione del dipendente
     * 
     * Tipo LocalDate: rappresenta una data senza ora (YYYY-MM-DD).
     */
    private LocalDate dataAssunzione;

    /**
     * @ManyToOne - Relazione molti-a-uno con Reparto
     * 
     * Molti dipendenti possono appartenere a UN reparto.
     * 
     * JPA crea una foreign key "reparto_id" nella tabella dipendenti
     * che punta alla tabella reparti.
     */
    @ManyToOne
    
    /**
     * @JoinColumn(name = "reparto_id") - Specifica la foreign key
     * 
     * Indica il nome della colonna che conterrà l'ID del reparto.
     * Nel DB: colonna "reparto_id" nella tabella "dipendenti".
     */
    @JoinColumn(name = "reparto_id")
    private Reparto reparto;

    /**
     * dataCreazione - Timestamp di creazione del record
     * 
     * Viene impostato automaticamente quando il dipendente
     * viene inserito per la prima volta nel database.
     */
    private LocalDateTime dataCreazione;

    /**
     * dataUltimoAggiornamento - Timestamp dell'ultimo aggiornamento
     * 
     * Viene aggiornato ogni volta che il dipendente viene modificato.
     */
    private LocalDateTime dataUltumoAggiornamento;

    /**
     * @PrePersist - Callback eseguito PRIMA del salvataggio (INSERT)
     * 
     * Questo metodo viene chiamato automaticamente da JPA
     * prima di inserire un nuovo record nel database.
     * 
     * Imposta entrambi i timestamp al momento corrente.
     */
    @PrePersist
    public void onCreate(){
        dataCreazione = LocalDateTime.now();
        dataUltumoAggiornamento = LocalDateTime.now();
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
    public void onUpdate(){
        dataUltumoAggiornamento = LocalDateTime.now();
    }

    // ==========================================================================
    // GETTER - Metodi per leggere i valori dei campi
    // ==========================================================================
    // I getter sono necessari a Hibernate per accedere ai campi
    // durante le operazioni di lettura dal database.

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

    public Reparto getReparto() {
        return reparto;
    }

    public LocalDateTime getDataCreazione() {
        return dataCreazione;
    }

    public LocalDateTime getDataUltumoAggiornamento() {
        return dataUltumoAggiornamento;
    }

    // ==========================================================================
    // SETTER - Metodi per modificare i valori dei campi
    // ==========================================================================
    // I setter sono necessari a Hibernate per impostare i valori
    // durante le operazioni di scrittura sul database.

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
     * setReparto - Associa un reparto al dipendente
     * 
     * @param reparto Oggetto Reparto da associare
     * 
     * Questo metodo stabilisce la relazione molti-a-uno.
     * Nel database, viene impostata la foreign key reparto_id.
     */
    public void setReparto(Reparto reparto) {
        this.reparto = reparto;
    }
}
