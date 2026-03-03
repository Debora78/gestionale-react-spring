package com.progetto.gestionale.service;

/**
 * ============================================================================
 * FILE: RepartoService.java
 * ============================================================================
 * Interfaccia per il Service dei Reparti.
 * Definisce il contratto (metodi che devono essere implementati)
 * per la logica di business relativa ai reparti aziendali.
 * 
 * Pattern utilizzato: Service Layer Pattern
 * - Il service separa la logica di business dal controller
 * - Il controller gestisce le richieste HTTP
 * - Il service gestisce le regole di business e coordina i repository
 * 
 * Metodi definiti:
 * - CRUD completo: crea, leggi (tutti, per ID, per nome), aggiorna, elimina
 * 
 * @author Industriatech
 * @version 1.0
 */

import com.progetto.gestionale.entity.Reparto;

import java.util.List;
import java.util.Optional;

/**
 * Interfaccia RepartoService
 * 
 * Questa interfaccia definisce i metodi che la classe implementativa
 * (RepartoServiceImpl) dovrà obbligatoriamente implementare.
 * 
 * Particolarità:
 * - Interfaccia semplice senza gestione di relazioni complesse
 * - Il reparto è un'entità "padre" (ha figli: dipendenti, progetti)
 */
public interface RepartoService {

    /**
     * creaReparto - Crea un nuovo reparto
     * 
     * @param reparto Entità Reparto da salvare
     * @return Il reparto salvato con ID generato
     * 
     * Logica di business:
     * - Salva il reparto nel database tramite il repository
     * - Gestisce la transazione
     * 
     * Nota: L'unicità del nome è gestita dal database
     * (vincolo @Column(unique = true) nell'entity).
     */
    Reparto creaReparto(Reparto reparto);

    /**
     * trovaTutti - Recupera tutti i reparti dal database
     * 
     * @return Lista di tutti i reparti presenti nel database
     * 
     * Utilizzato per:
     * - Popolare la pagina Reparti (card view)
     * - Popolare le select nei form di Dipendenti e Progetti
     */
    List<Reparto> trovaTutti();

    /**
     * trovaPerId - Recupera un reparto per ID
     * 
     * @param id ID del reparto da cercare
     * @return Optional contenente il reparto se trovato, vuoto altrimenti
     * 
     * Optional: classe Java che rappresenta un valore opzionale
     * - Se il reparto esiste: Optional.contains(reparto)
     * - Se non esiste: Optional.isEmpty()
     * 
     * Utilizzato per:
     * - Recupero singolo reparto
     * - Validazione prima di aggiornamenti
     * - Associazione reparto a dipendenti/progetti
     */
    Optional<Reparto> trovaPerId(Long id);

    /**
     * trovaPerNome - Recupera un reparto per nome
     * 
     * @param nome Nome del reparto da cercare
     * @return Optional contenente il reparto se trovato, vuoto altrimenti
     * 
     * Utilizzato per:
     * - Ricerca rapida per nome
     * - Verifica esistenza reparto
     */
    Optional<Reparto> trovaPerNome(String nome);

    /**
     * aggiornaReparto - Aggiorna un reparto esistente
     * 
     * @param id ID del reparto da aggiornare
     * @param repartoAggiornato Entità con i nuovi dati
     * @return Il reparto aggiornato
     * 
     * Logica di business:
     * - Verifica che il reparto esista (altrimenti lancia eccezione)
     * - Aggiorna i campi: nome, descrizione
     * - Salva le modifiche nel database
     * - Gestisce la transazione
     */
    Reparto aggiornaReparto(Long id, Reparto repartoAggiornato);

    /**
     * elimina - Elimina un reparto dal database
     * 
     * @param id ID del reparto da eliminare
     * 
     * Logica di business:
     * - Elimina il reparto dal database
     * - Gestisce la transazione
     * 
     * ATTENZIONE: L'eliminazione potrebbe fallire se il reparto
     * è associato a dipendenti o progetti (vincoli di integrità
     * referenziale). In quel caso, il database lancerà un'eccezione
     * di foreign key constraint violation.
     * 
     * Best practice: Prima di eliminare, verificare che il reparto
     * non abbia dipendenti o progetti associati.
     */
    void elimina(Long id);
}
