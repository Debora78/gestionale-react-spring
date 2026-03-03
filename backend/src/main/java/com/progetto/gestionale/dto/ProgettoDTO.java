package com.progetto.gestionale.dto;

/**
 * ============================================================================
 * FILE: ProgettoDTO.java
 * ============================================================================
 * Data Transfer Object (DTO) per il trasferimento dati dei Progetti.
 * Questa classe viene usata per scambiare dati tra frontend e backend,
 * senza esporre direttamente l'entità JPA.
 * 
 * Differenze rispetto all'entity Progetto:
 * - repartoId: solo l'ID del reparto, non l'oggetto completo
 * - dipendentiId: lista di ID dei dipendenti, non gli oggetti completi
 * - Nessuna annotazione JPA
 * 
 * Questo approccio riduce il coupling e la quantità di dati scambiati.
 * 
 * @author Industriatech
 * @version 1.0
 */

import java.time.LocalDate;
import java.util.List;

/**
 * Classe DTO per il trasferimento dati dei progetti.
 * 
 * I campi sono gli stessi dell'entità Progetto, ma le relazioni
 * sono rappresentate come ID invece che oggetti complessi.
 */
public class ProgettoDTO {

    /**
     * id - Identificativo univoco del progetto
     * 
     * Tipo Long per supportare grandi quantità di record.
     * Generato automaticamente dal database (auto-increment).
     */
    private Long id;

    /**
     * nome - Nome del progetto
     * 
     * Campo obbligatorio per la creazione.
     * Esempi: "Sviluppo Nuovo Prodotto", "Migrazione Cloud", "Espansione Mercato"
     */
    private String nome;

    /**
     * budget - Budget allocato per il progetto in euro
     * 
     * Tipo double per gestire valori decimali.
     * Campo obbligatorio per la creazione.
     * 
     * Nel frontend viene formattato come: € {budget.toFixed(2)}
     */
    private double budget;

    /**
     * dataInizio - Data di inizio del progetto
     * 
     * Formato: YYYY-MM-DD (es. "2024-01-15")
     * Tipo LocalDate per rappresentare una data senza ora.
     * Campo obbligatorio per la creazione.
     */
    private LocalDate dataInizio;

    /**
     * dataFine - Data di fine prevista del progetto
     * 
     * Formato: YYYY-MM-DD (es. "2024-12-31")
     * Campo opzionale: può essere null se il progetto è in corso
     * o non ha una data di fine definita.
     */
    private LocalDate dataFine;

    /**
     * repartoId - ID del reparto responsabile del progetto
     * 
     * IMPORTANTE: Non uso l'oggetto Reparto completo, ma solo il suo ID.
     * 
     * Motivazione:
     * - Riduzione del coupling (basso accoppiamento)
     * - Minore quantità di dati scambiati
     * - Il client può fare una chiamata separata per i dettagli del reparto
     * 
     * Nel frontend, questo ID è usato per:
     * - Popolare la select del form con i reparti
     * - Visualizzare "Reparto #X" nella tabella
     */
    private Long repartoId;

    /**
     * dipendentiId - Lista degli ID dei dipendenti assegnati al progetto
     * 
     * IMPORTANTE: Non uso la lista di oggetti Dipendente completi,
     * ma solo una lista di ID numerici.
     * 
     * Tipo: List<Long> - lista di numeri interi lunghi
     * 
     * Motivazione:
     * - Relazione molti-a-molti: un progetto ha molti dipendenti,
     *   un dipendente lavora su molti progetti
     * - Inviare solo gli ID riduce drasticamente la dimensione del JSON
     * - Il frontend può usare questi ID per mostrare i nomi dei dipendenti
     * 
     * Esempio: [1, 5, 12] significa che i dipendenti con ID 1, 5 e 12
     * sono assegnati a questo progetto.
     * 
     * Nel frontend, questo campo è gestito da un multi-select che
     * permette di selezionare più dipendenti tenendo premuto Ctrl.
     */
    private List<Long> dipendentiId;


    // ==========================================================================
    // GETTER - Metodi per leggere i valori dei campi
    // ==========================================================================
    // Jackson usa i getter per serializzare l'oggetto in JSON
    // quando invia una risposta al client.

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

    public Long getRepartoId() {
        return repartoId;
    }

    /**
     * getDipendentiId - Ottiene la lista degli ID dei dipendenti
     * 
     * @return Lista di Long con gli ID dei dipendenti assegnati
     * 
     * Questo getter è usato da:
     * - Jackson per serializzare la lista in JSON
     * - MapperUtils per convertire DTO in Entity
     */
    public List<Long> getDipendentiId() {
        return dipendentiId;
    }

    // ==========================================================================
    // SETTER - Metodi per modificare i valori dei campi
    // ==========================================================================
    // Jackson usa i setter per deserializzare il JSON ricevuto
    // e popolare l'oggetto DTO.

    public void setId(Long id) {
        this.id = id;
    }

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
     * setRepartoId - Imposta l'ID del reparto responsabile
     * 
     * @param repartoId ID numerico del reparto
     * 
     * Questo metodo è usato quando:
     * 1. Il client invia un nuovo progetto con un reparto associato
     * 2. MapperUtils converte un'entity in DTO e estrae solo l'ID
     */
    public void setRepartoId(Long repartoId) {
        this.repartoId = repartoId;
    }

    /**
     * setDipendentiId - Imposta la lista degli ID dei dipendenti
     * 
     * @param dipendentiId Lista di Long con gli ID dei dipendenti
     * 
     * Questo metodo è usato quando:
     * 1. Il client invia un progetto con i dipendenti selezionati
     * 2. MapperUtils converte un'entity in DTO ed estrae gli ID
     * 
     * Esempio di utilizzo:
     * dto.setDipendentiId(Arrays.asList(1L, 5L, 12L));
     */
    public void setDipendentiId(List<Long> dipendentiId) {
        this.dipendentiId = dipendentiId;
    }
}
