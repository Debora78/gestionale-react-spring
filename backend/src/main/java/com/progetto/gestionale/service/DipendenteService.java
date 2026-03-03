package com.progetto.gestionale.service;

/**
 * ============================================================================
 * FILE: DipendenteService.java
 * ============================================================================
 * Interfaccia per il Service dei Dipendenti.
 * Definisce il contratto (contratto = metodi che devono essere implementati)
 * per la logica di business relativa ai dipendenti.
 * 
 * Pattern utilizzato: Service Layer Pattern
 * - Il service separa la logica di business dal controller
 * - Il controller gestisce le richieste HTTP
 * - Il service gestisce le regole di business e coordina i repository
 * 
 * Metodi definiti:
 * - CRUD completo: crea, leggi (tutti, per ID, per email, per ruolo, per stipendio), aggiorna, elimina
 * - Query specializzate: ricerca per email, ruolo, stipendio
 * 
 * @author Industriatech
 * @version 1.0
 */

import com.progetto.gestionale.entity.Dipendente;

import java.util.List;
import java.util.Optional;

/**
 * Interfaccia DipendenteService
 * 
 * Questa interfaccia definisce i metodi che la classe implementativa
 * (DipendenteServiceImpl) dovrà obbligatoriamente implementare.
 * 
 * Vantaggi dell'uso delle interfacce:
 * - Disaccoppiamento: il controller dipende dall'interfaccia, non dall'implementazione
 * - Testabilità: posso mockare il service nei test
 * - Flessibilità: posso cambiare implementazione senza modificare il controller
 */
public interface DipendenteService {

    /**
     * creaDipendente - Crea un nuovo dipendente
     * 
     * @param dipendente Entità Dipendente da salvare
     * @return Il dipendente salvato con ID generato
     * 
     * Logica di business:
     * - Controlla che l'email non esista già (unicità)
     * - Salva il dipendente nel database tramite il repository
     * - Gestisce la transazione
     */
    Dipendente creaDipendente(Dipendente dipendente);

    /**
     * trovaTutti - Recupera tutti i dipendenti dal database
     * 
     * @return Lista di tutti i dipendenti presenti nel database
     * 
     * Utilizzato per popolare la tabella nella pagina frontend.
     */
    List<Dipendente> trovaTutti();

    /**
     * trovaPerId - Recupera un dipendente per ID
     * 
     * @param id ID del dipendente da cercare
     * @return Optional contenente il dipendente se trovato, vuoto altrimenti
     * 
     * Optional: classe Java che rappresenta un valore opzionale (può essere presente o assente)
     * - Se il dipendente esiste: Optional.contains(dipendente)
     * - Se non esiste: Optional.isEmpty()
     * 
     * Utilizzato per:
     * - Recupero singolo dipendente
     * - Validazione prima di aggiornamenti
     */
    Optional<Dipendente> trovaPerId(Long id);

    /**
     * trovaPerEmail - Recupera un dipendente per email
     * 
     * @param email Email del dipendente da cercare
     * @return Optional contenente il dipendente se trovato, vuoto altrimenti
     * 
     * Utilizzato per:
     * - Verifica unicità email prima della creazione
     * - Ricerca rapida per email
     */
    Optional<Dipendente> trovaPerEmail(String email);

    /**
     * trovaPerRuolo - Recupera dipendenti per ruolo
     * 
     * @param ruolo Ruolo da cercare (es. "Sviluppatore")
     * @return Lista di dipendenti con quel ruolo
     * 
     * Utilizzato per filtrare dipendenti per categoria professionale.
     * La ricerca è case-sensitive (dipende dall'implementazione nel repository).
     */
    List<Dipendente> trovaPerRuolo(String ruolo);

    /**
     * trovaConStipendioMaggioreDi - Recupera dipendenti con stipendio > valore
     * 
     * @param stipendio Valore minimo di stipendio
     * @return Lista di dipendenti con stipendio maggiore del valore specificato
     * 
     * Utilizzato per analisi retributive o filtraggio avanzato.
     */
    List<Dipendente> trovaConStipendioMaggioreDi(double stipendio);

    /**
     * aggiornaDipendente - Aggiorna un dipendente esistente
     * 
     * @param id ID del dipendente da aggiornare
     * @param dipendenteAggiornato Entità con i nuovi dati
     * @return Il dipendente aggiornato
     * 
     * Logica di business:
     * - Verifica che il dipendente esista (altrimenti lancia eccezione)
     * - Aggiorna i campi: nome, cognome, stipendio, reparto
     * - Salva le modifiche nel database
     * - Gestisce la transazione
     */
    Dipendente aggiornaDipendente(Long id, Dipendente dipendenteAggiornato);

    /**
     * elimina - Elimina un dipendente dal database
     * 
     * @param id ID del dipendente da eliminare
     * 
     * Logica di business:
     * - Verifica che il dipendente esista (altrimenti lancia eccezione)
     * - Elimina il dipendente dal database
     * - Gestisce la transazione
     * 
     * ATTENZIONE: Se il dipendente è associato a progetti,
     * l'eliminazione potrebbe fallire per vincoli di integrità.
     */
    void elimina(Long id);
}
