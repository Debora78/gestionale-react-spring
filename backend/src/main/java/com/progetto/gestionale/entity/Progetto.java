package com.progetto.gestionale.entity;

/**
 * ============================================================================
 * FILE: Progetto.java
 * ============================================================================
 * Entity class che rappresenta la tabella "progetti" nel database.
 * Ogni istanza di questa classe corrisponde a una riga della tabella.
 * 
 * Campi del progetto:
 * - id: identificativo univoco (auto-generato)
 * - nome: nome del progetto
 * - budget: budget allocato in euro
 * - dataInizio: data di inizio del progetto
 * - dataFine: data di fine prevista
 * - reparto: relazione molti-a-uno con Reparto (reparto responsabile)
 * - dipendenti: relazione molti-a-molti con Dipendente (team assegnato)
 * - dataCreazione, dataUltimoAggiornamento: timestamp automatici
 * 
 * @author Industriatech
 * @version 1.0
 */

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @Entity - Indica a JPA/Hibernate che questa classe è un'entità
 */
@Entity

/**
 * @Table(name = "progetti") - Specifica il nome della tabella
 */
@Table(name = "progetti")
public class Progetto {
    
    /**
     * @Id - Chiave primaria dell'entità
     */
    @Id
    
    /**
     * @GeneratedValue(strategy = GenerationType.IDENTITY)
     * Generazione automatica dell'ID tramite auto-incremento
     */
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * @NotBlank - Validazione: il nome non può essere vuoto
     * 
     * Nome del progetto (es. "Sviluppo Nuovo Prodotto", "Migrazione Cloud")
     */
    @NotBlank
    private String nome;

    /**
     * @Positive - Validazione: il budget deve essere positivo
     * 
     * Budget allocato per il progetto in euro.
     */
    @Positive
    private double budget;

    /**
     * dataInizio - Data di inizio del progetto
     * 
     * Tipo LocalDate: rappresenta una data senza ora (YYYY-MM-DD).
     */
    private LocalDate dataInizio;

    /**
     * dataFine - Data di fine prevista del progetto
     * 
     * Campo opzionale: può essere null se il progetto è in corso
     * o non ha una data di fine definita.
     */
    private LocalDate dataFine;

    /**
     * ==========================================================================
     * RELAZIONI CON ALTRE ENTITÀ
     * ==========================================================================
     */

    /**
     * @ManyToOne - Relazione molti-a-uno con Reparto
     * 
     * Molti progetti possono appartenere a UN reparto.
     * 
     * Esempio: Il progetto "Sviluppo App" appartiene al reparto "IT".
     * 
     * JPA crea una foreign key "reparto_id" nella tabella progetti
     * che punta alla tabella reparti.
     */
    @ManyToOne
    
    /**
     * @JoinColumn(name = "reparto_id") - Specifica la foreign key
     * 
     * Indica il nome della colonna che conterrà l'ID del reparto.
     */
    @JoinColumn(name = "reparto_id")
    private Reparto reparto;

    /**
     * @ManyToMany - Relazione molti-a-molti con Dipendente
     * 
     * Un progetto può avere molti dipendenti assegnati.
     * Un dipendente può lavorare su molti progetti.
     * 
     * Esempio: 
     * - Il progetto "Sviluppo App" ha 5 dipendenti assegnati.
     * - Il dipendente "Mario Rossi" lavora su 3 progetti.
     * 
     * JPA crea automaticamente una TABELLA DI JOIN (ponte) per gestire
     * la relazione molti-a-molti.
     */
    @ManyToMany
    
    /**
     * @JoinTable - Configura la tabella di join per la relazione molti-a-molti
     * 
     * name = "progetti_dipendenti": nome della tabella ponte
     * joinColumns: foreign key che punta a questa entità (progetto_id)
     * inverseJoinColumns: foreign key che punta all'altra entità (dipendente_id)
     * 
     * La tabella ponte conterrà:
     * - progetto_id: ID del progetto
     * - dipendente_id: ID del dipendente assegnato
     */
    @JoinTable(
            name = "progetti_dipendenti",
            joinColumns = @JoinColumn(name = "progetto_id"),
            inverseJoinColumns = @JoinColumn(name = "dipendente_id")
    )
    private List<Dipendente> dipendenti;

    /**
     * dataCreazione - Timestamp di creazione del record
     */
    private LocalDateTime dataCreazione;
    
    /**
     * dataUltimoAggiornamento - Timestamp dell'ultimo aggiornamento
     */
    private LocalDateTime dataUltimoAggiornamento;

    /**
     * @PrePersist - Callback eseguito PRIMA del salvataggio (INSERT)
     * 
     * Imposta entrambi i timestamp al momento corrente.
     */
    @PrePersist
    public void onCreate(){
        dataCreazione = LocalDateTime.now();
        dataUltimoAggiornamento = LocalDateTime.now();
    }
    
    /**
     * @PreUpdate - Callback eseguito PRIMA dell'aggiornamento (UPDATE)
     * 
     * Aggiorna solo il timestamp di ultimo aggiornamento.
     */
    @PreUpdate
    public void onUpdate(){
        dataUltimoAggiornamento = LocalDateTime.now();
    }

    // ==========================================================================
    // GETTER - Metodi per leggere i valori dei campi
    // ==========================================================================

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getBudget() {
        return budget;
    }

    public LocalDate getDataInizio() {
        return dataInizio;
    }

    public LocalDate getDataFine() {
        return dataFine;
    }

    /**
     * getReparto - Ottiene il reparto responsabile del progetto
     * 
     * @return Oggetto Reparto associato al progetto
     */
    public Reparto getReparto() {
        return reparto;
    }

    /**
     * getDipendenti - Ottiene la lista dei dipendenti assegnati
     * 
     * @return Lista di Dipendente assegnati al progetto
     * 
     * JPA carica questa lista lazy (solo quando richiesta) per
     * ottimizzare le prestazioni.
     */
    public List<Dipendente> getDipendenti() {
        return dipendenti;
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

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public void setDataInizio(LocalDate dataInizio) {
        this.dataInizio = dataInizio;
    }

    public void setDataFine(LocalDate dataFine) {
        this.dataFine = dataFine;
    }

    /**
     * setReparto - Associa un reparto al progetto
     * 
     * @param reparto Oggetto Reparto da associare
     * 
     * Questo metodo stabilisce la relazione molti-a-uno.
     * Nel database, viene impostata la foreign key reparto_id.
     */
    public void setReparto(Reparto reparto) {
        this.reparto = reparto;
    }

    /**
     * setDipendenti - Imposta la lista dei dipendenti assegnati
     * 
     * @param dipendenti Lista di Dipendente da assegnare al progetto
     * 
     * Questo metodo gestisce la relazione molti-a-molti.
     * JPA aggiornerà la tabella di join progetti_dipendenti.
     */
    public void setDipendenti(List<Dipendente> dipendenti) {
        this.dipendenti = dipendenti;
    }
}
