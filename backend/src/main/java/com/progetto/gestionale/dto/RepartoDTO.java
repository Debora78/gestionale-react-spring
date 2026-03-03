package com.progetto.gestionale.dto;

/**
 * ============================================================================
 * FILE: RepartoDTO.java
 * ============================================================================
 * Data Transfer Object (DTO) per il trasferimento dati dei Reparti.
 * Questa classe viene usata per scambiare dati tra frontend e backend,
 * senza esporre direttamente l'entità JPA.
 * 
 * Il DTO dei reparti è più semplice rispetto ad altri perché:
 * - Non ha relazioni con altre entità (è un'entità "padre")
 * - Ha solo 3 campi: id, nome, descrizione
 * - Non include i timestamp di creazione/aggiornamento
 * 
 * @author Industriatech
 * @version 1.0
 */

/**
 * Classe DTO per il trasferimento dati dei reparti.
 * 
 * I campi sono gli stessi dell'entità Reparto, ma:
 * - Non ci sono annotazioni JPA (@Entity, @Column, ecc.)
 * - La classe è "pura": solo dati, nessuna logica di business
 * - Serializzabile in JSON per le API REST
 * 
 * Utilizzi principali:
 * 1. Risposta API: lista di tutti i reparti per la pagina Reparti
 * 2. Select nei form: Dipendenti e Progetti usano i reparti per le select
 * 3. Creazione/Aggiornamento: dati inviati dal client per salvare un reparto
 */
public class RepartoDTO {

    /**
     * id - Identificativo univoco del reparto
     * 
     * Tipo Long per supportare grandi quantità di record.
     * Generato automaticamente dal database (auto-increment).
     * 
     * Nel frontend, questo campo è usato per:
     * - Identificare il reparto nelle operazioni di modifica
     * - Chiave per le card nella pagina Reparti (key={reparto.id})
     * - Valore delle option nelle select (value={reparto.id})
     */
    private Long id;

    /**
     * nome - Nome del reparto
     * 
     * Campo obbligatorio per la creazione.
     * Deve essere UNICO nel database (vincolo @Column(unique = true)
     * nell'entity).
     * 
     * Esempi: "Amministrazione", "Produzione", "IT", "Risorse Umane",
     * "Marketing", "Vendite", "Qualità"
     * 
     * Nel frontend è visualizzato come:
     * - Titolo della card nella pagina Reparti
     * - Opzione nella select per Dipendenti e Progetti
     */
    private String nome;

    /**
     * descrizione - Descrizione delle attività del reparto
     * 
     * Campo opzionale (può essere null o vuoto).
     * 
     * Esempi:
     * - "Gestione contabilità, fatturazione e bilancio aziendale"
     * - "Sviluppo software, manutenzione sistemi IT e supporto tecnico"
     * - "Pianificazione e controllo della produzione"
     * 
     * Nel frontend è visualizzata nella card del reparto,
     * sotto il nome. Se vuota, la sezione non viene mostrata.
     */
    private String descrizione;


    // ==========================================================================
    // GETTER - Metodi per leggere i valori dei campi
    // ==========================================================================
    // Jackson (libreria di serializzazione JSON) usa i getter per:
    // - Leggere i valori dei campi quando serializza l'oggetto in JSON
    // - Inviare i dati al client come risposta HTTP
    //
    // MapperUtils usa i getter per convertire DTO in Entity

    /**
     * getId - Ottiene l'ID del reparto
     * 
     * @return ID numerico del reparto
     * 
     * Usato da:
     * - Jackson per serializzare l'ID nel JSON di risposta
     * - MapperUtils per copiare l'ID durante la conversione
     */
    public Long getId() {
        return id;
    }

    /**
     * getNome - Ottiene il nome del reparto
     * 
     * @return Nome del reparto (stringa unica)
     * 
     * Usato da:
     * - Jackson per serializzare il nome nel JSON
     * - MapperUtils per copiare il nome durante la conversione
     */
    public String getNome() {
        return nome;
    }

    /**
     * getDescrizione - Ottiene la descrizione del reparto
     * 
     * @return Descrizione delle attività (può essere null)
     * 
     * Usato da:
     * - Jackson per serializzare la descrizione nel JSON
     * - MapperUtils per copiare la descrizione durante la conversione
     */
    public String getDescrizione() {
        return descrizione;
    }

    // ==========================================================================
    // SETTER - Metodi per modificare i valori dei campi
    // ==========================================================================
    // Jackson usa i setter per:
    // - Impostare i valori quando deserializza il JSON ricevuto dal client
    // - Popolare l'oggetto DTO con i dati della richiesta HTTP
    //
    // MapperUtils usa i setter per convertire Entity in DTO

    /**
     * setId - Imposta l'ID del reparto
     * 
     * @param id ID numerico del reparto
     * 
     * Usato da:
     * - Jackson quando deserializza un JSON con campo "id"
     * - MapperUtils quando converte Entity in DTO
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * setNome - Imposta il nome del reparto
     * 
     * @param nome Nome del reparto (deve essere unico)
     * 
     * Usato da:
     * - Jackson quando deserializza un JSON con campo "nome"
     * - MapperUtils quando converte Entity in DTO
     * 
     * Validazione: il backend controlla che il nome non sia duplicato
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * setDescrizione - Imposta la descrizione del reparto
     * 
     * @param descrizione Descrizione delle attività
     * 
     * Usato da:
     * - Jackson quando deserializza un JSON con campo "descrizione"
     * - MapperUtils quando converte Entity in DTO
     */
    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }
}
