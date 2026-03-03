package com.progetto.gestionale.service;

/**
 * ============================================================================
 * FILE: ProgettoService.java
 * ============================================================================
 * Interfaccia per il Service dei Progetti.
 * Definisce il contratto (metodi che devono essere implementati)
 * per la logica di business relativa ai progetti.
 * 
 * Pattern utilizzato: Service Layer Pattern
 * - Il service separa la logica di business dal controller
 * - Il controller gestisce le richieste HTTP
 * - Il service gestisce le regole di business e coordina i repository
 * 
 * Metodi definiti:
 * - CRUD completo: crea, leggi (tutti, per ID, per nome), aggiorna, elimina
 * - Gestione relazioni: reparto (uno-a-molti), dipendenti (molti-a-molti)
 * 
 * @author Industriatech
 * @version 1.0
 */

import com.progetto.gestionale.dto.ProgettoDTO;
import com.progetto.gestionale.entity.Progetto;

import java.util.List;
import java.util.Optional;

/**
 * Interfaccia ProgettoService
 * 
 * Questa interfaccia definisce i metodi che la classe implementativa
 * (ProgettoServiceImpl) dovrà obbligatoriamente implementare.
 * 
 * Particolarità:
 * - I metodi usano sia Entity che DTO (coerenza con l'implementazione)
 * - Gestisce relazioni complesse (reparto e dipendenti)
 */
public interface ProgettoService {

    /**
     * creaProgetto - Crea un nuovo progetto
     * 
     * @param progetto Oggetto ProgettoDTO con i dati del progetto
     * @return Il progetto salvato come Entity
     * 
     * Logica di business:
     * - Verifica che il nome del progetto non esista già (unicità)
     * - Converte il DTO in Entity (MapperUtils)
     * - Recupera il reparto dal database usando repartoId
     * - Recupera la lista dei dipendenti usando dipendentiId
     * - Associa reparto e dipendenti al progetto
     * - Salva il progetto nel database
     * - Gestisce la transazione
     */
    Progetto creaProgetto(ProgettoDTO progetto);

    /**
     * trovaTutti - Recupera tutti i progetti dal database
     * 
     * @return Lista di tutti i progetti presenti nel database
     * 
     * Utilizzato per popolare la tabella nella pagina frontend.
     * I progetti includono le relazioni con reparto e dipendenti.
     */
    List<Progetto> trovaTutti();

    /**
     * trovaPerId - Recupera un progetto per ID
     * 
     * @param id ID del progetto da cercare
     * @return Optional contenente il progetto se trovato, vuoto altrimenti
     * 
     * Optional: classe Java che rappresenta un valore opzionale
     * - Se il progetto esiste: Optional.contains(progetto)
     * - Se non esiste: Optional.isEmpty()
     * 
     * Utilizzato per:
     * - Recupero singolo progetto
     * - Validazione prima di aggiornamenti
     */
    Optional<Progetto> trovaPerId(long id);

    /**
     * trovaPerNome - Recupera un progetto per nome
     * 
     * @param nome Nome del progetto da cercare
     * @return Optional contenente il progetto se trovato, vuoto altrimenti
     * 
     * Utilizzato per:
     * - Ricerca rapida per nome
     * - Verifica unicità nome prima della creazione
     */
    Optional<Progetto> trovaPerNome(String nome);

    /**
     * aggiornaProgetto - Aggiorna un progetto esistente
     * 
     * @param id ID del progetto da aggiornare
     * @param progettoAggiornato Entità con i nuovi dati
     * @return Il progetto aggiornato
     * 
     * Logica di business:
     * - Verifica che il progetto esista (altrimenti lancia eccezione)
     * - Aggiorna i campi: nome, budget, dataFine
     * - Salva le modifiche nel database
     * - Gestisce la transazione
     * 
     * Nota: L'aggiornamento delle relazioni (reparto, dipendenti)
     * richiede logica aggiuntiva non inclusa in questo metodo base.
     */
    Progetto aggiornaProgetto(Long id, Progetto progettoAggiornato);

    /**
     * elimina - Elimina un progetto dal database
     * 
     * @param id ID del progetto da eliminare
     * 
     * Logica di business:
     * - Verifica che il progetto esista (altrimenti lancia eccezione)
     * - Elimina il progetto dal database
     * - Gestisce la transazione
     * 
     * ATTENZIONE: Se il progetto è associato a dipendenti,
     * l'eliminazione potrebbe richiedere la gestione della tabella
     * di join progetti_dipendenti.
     */
    void elimina(Long id);
}
