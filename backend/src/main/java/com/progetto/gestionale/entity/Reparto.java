package com.progetto.gestionale.entity;

/**
 * ============================================================================
 * FILE: Reparto.java
 * ============================================================================
 * Entity class che rappresenta la tabella "reparti" nel database.
 * Ogni istanza di questa classe corrisponde a una riga della tabella.
 * 
 * Campi del reparto:
 * - id: identificativo univoco (auto-generato)
 * - nome: nome del reparto (unico, non ripetibile)
 * - descrizione: descrizione delle attività del reparto
 * - dipendenti: relazione uno-a-molti con Dipendente
 * - dataCreazione, dataUltimoAggiornamento: timestamp automatici
 * 
 * Esempi di reparti: "Amministrazione", "Produzione", "IT", "Risorse Umane"
 * 
 * @author Industriatech
 * @version 1.0
 */

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @Entity - Indica a JPA/Hibernate che questa classe è un'entità
 * 
 * JPA creerà una tabella nel database con nome "reparti"
 * e colonne corrispondenti ai campi della classe.
 */
@Entity

/**
 * @Table(name = "reparti") - Specifica il nome della tabella
 * 
 * Per convenzione JPA userebbe il nome della classe (Reparto),
 * ma con @Table possiamo specificare un nome personalizzato.
 * È una best practice per avere nomi espliciti.
 */
@Table(name = "reparti")
public class Reparto {
    
    /**
     * @Id - Indica che questo campo è la chiave primaria
     * 
     * La chiave primaria identifica univocamente ogni reparto.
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
     * @NotBlank - Validazione: il nome non può essere vuoto o null
     * 
     * Il nome del reparto è obbligatorio per il salvataggio.
     * Esempi: "Amministrazione", "Produzione", "IT", "Marketing"
     */
    @NotBlank
    
    /**
     * @Column(unique = true) - Vincolo di unicità sul database
     * 
     * Non possono esistere due reparti con lo stesso nome.
     * Il database crea un indice unique su questa colonna.
     * 
     * Questo vincolo previene duplicati accidentali nel database.
     * Se si prova a inserire un reparto con nome esistente,
     * il database lancerà un'eccezione di violazione di unicità.
     */
    @Column(unique = true)
    private String nome;

    /**
     * descrizione - Descrizione delle attività del reparto
     * 
     * Campo opzionale (può essere null o vuoto).
     * Esempio: "Gestione contabilità, fatturazione e bilancio"
     * 
     * Non ho specificato @Column perché non ci sono proprietà
     * particolari da configurare (usa i default di JPA).
     */
    private String descrizione;

    /**
     * ==========================================================================
     * RELAZIONI CON ALTRE ENTITÀ
     * ==========================================================================
     */

    /**
     * @OneToMany(mappedBy = "reparto") - Relazione uno-a-molti con Dipendente
     * 
     * Un reparto può avere molti dipendenti associati.
     * 
     * Esempio: Il reparto "IT" ha 10 dipendenti assegnati.
     * 
     * mappedBy = "reparto": indica che la relazione è gestita
     * dall'entità Dipendente nel campo "reparto".
     * 
     * La foreign key si trova nella tabella "dipendenti",
     * non nella tabella "reparti". Questa è la proprietà
     * "inversa" della relazione.
     */
    @OneToMany(mappedBy = "reparto")
    private List<Dipendente> dipendenti;

    /**
     * dataCreazione - Timestamp di creazione del record
     * 
     * Viene impostato automaticamente quando il reparto
     * viene inserito per la prima volta nel database.
     */
    private LocalDateTime dataCreazione;

    /**
     * dataUltimoAggiornamento - Timestamp dell'ultimo aggiornamento
     * 
     * Viene aggiornato ogni volta che il reparto viene modificato.
     */
    private LocalDateTime dataUltimoAggiornamento;

    // ==========================================================================
    // GETTER - Metodi per leggere i valori dei campi
    // ==========================================================================
    // I getter sono necessari a Hibernate per accedere ai campi
    // durante le operazioni di lettura dal database.

    /**
     * getId - Ottiene l'ID del reparto
     * @return ID numerico del reparto
     */
    public Long getId() {
        return id;
    }

    /**
     * getNome - Ottiene il nome del reparto
     * @return Nome del reparto (stringa unica)
     */
    public String getNome() {
        return nome;
    }

    /**
     * getDescrizione - Ottiene la descrizione del reparto
     * @return Descrizione delle attività (può essere null)
     */
    public String getDescrizione() {
        return descrizione;
    }

    /**
     * getDipendenti - Ottiene la lista di dipendenti del reparto
     * 
     * @return Lista di Dipendente associati al reparto
     * 
     * JPA carica questa lista lazy (solo quando richiesta) per
     * ottimizzare le prestazioni. Se accedi a questa lista fuori
     * da una transazione, potresti ottenere LazyInitializationException.
     */
    public List<Dipendente> getDipendenti() {
        return dipendenti;
    }

    /**
     * getDataCreazione - Ottiene la data di creazione del record
     * @return Timestamp di creazione
     */
    public LocalDateTime getDataCreazione() {
        return dataCreazione;
    }

    /**
     * getDataUltimoAggiornamento - Ottiene la data di ultimo aggiornamento
     * @return Timestamp di ultimo aggiornamento
     */
    public LocalDateTime getDataUltimoAggiornamento() {
        return dataUltimoAggiornamento;
    }

    // ==========================================================================
    // SETTER - Metodi per modificare i valori dei campi
    // ==========================================================================
    // I setter sono necessari a Hibernate per impostare i valori
    // durante le operazioni di scrittura sul database.

    /**
     * setNome - Imposta il nome del reparto
     * @param nome Nome del reparto (deve essere unico)
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * setDescrizione - Imposta la descrizione del reparto
     * @param descrizione Descrizione delle attività
     */
    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    /**
     * setDipendenti - Imposta la lista di dipendenti del reparto
     * @param dipendenti Lista di Dipendente da associare
     * 
     * Questo metodo è usato da Hibernate per popolare la relazione
     * uno-a-molti quando carica un reparto dal database.
     */
    public void setDipendenti(List<Dipendente> dipendenti) {
        this.dipendenti = dipendenti;
    }

    // ==========================================================================
    // CALLBACK DEL CICLO DI VITA
    // ==========================================================================
    // Questi metodi vengono chiamati automaticamente da JPA/Hibernate
    // in specifici momenti del ciclo di vita dell'entità.

    /**
     * @PrePersist - Callback eseguito PRIMA del salvataggio (INSERT)
     * 
     * Questo metodo viene chiamato automaticamente da JPA
     * prima di inserire un nuovo record nel database.
     * 
     * Imposta entrambi i timestamp al momento corrente.
     * 
     * Non serve annotare esplicitamente il metodo con @PrePersist
     * se il metodo ha già il nome convenzionale "onCreate" e la
     * classe ha l'annotation @EntityListeners (implicito in JPA).
     */
    @PrePersist
    public void onCreate(){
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
    public void onUpdate(){
        dataUltimoAggiornamento = LocalDateTime.now();
    }
}
