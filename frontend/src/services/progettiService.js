/**
 * ============================================================================
 * FILE: progettiService.js
 * ============================================================================
 * Service per la gestione delle chiamate API relative ai Progetti.
 * Incapsula tutte le operazioni CRUD verso il backend.
 * 
 * Funzioni principali:
 * - getProgetti: ottiene tutti i progetti
 * - getProgetto: ottiene un singolo progetto per ID
 * - creaProgetto: crea un nuovo progetto
 * - aggiornaProgetto: modifica un progetto esistente
 * - eliminaProgetto: rimuove un progetto
 * 
 * @author Industriatech
 * @version 1.0
 */

import axiosInstance from "../api/axiosInstance";

/**
 * progettiService - Oggetto che espone i metodi per le API dei progetti
 * 
 * Ogni metodo:
 * - Usa axiosInstance per le chiamate HTTP
 * - Estrae direttamente i dati dal response (response.data.data)
 * - Gestisce i promise con .then() per essere usato con async/await nei component
 */
export const progettiService = {
  /**
   * getProgetti - Recupera tutti i progetti dal server
   * 
   * @returns {Promise<Array>} Lista di tutti i progetti
   * @endpoint GET /api/progetti
   */
  getProgetti: () => axiosInstance.get("/api/progetti")
    .then(response => response.data.data),

  /**
   * getProgetto - Recupera un singolo progetto per ID
   * 
   * @param {number} id - ID del progetto da recuperare
   * @returns {Promise<Object>} Dati del progetto
   * @endpoint GET /api/progetti/:id
   */
  getProgetto: (id) => axiosInstance.get(`/api/progetti/${id}`)
    .then(response => response.data.data),

  /**
   * creaProgetto - Invia un nuovo progetto al server
   * 
   * @param {Object} progetto - Oggetto con i dati del progetto
   * @returns {Promise<Object>} Il progetto creato
   * @endpoint POST /api/progetti
   */
  creaProgetto: (progetto) =>
    axiosInstance.post("/api/progetti", progetto)
      .then(response => response.data.data),

  /**
   * aggiornaProgetto - Aggiorna un progetto esistente
   * 
   * @param {number} id - ID del progetto da aggiornare
   * @param {Object} progetto - Oggetto con i nuovi dati
   * @returns {Promise<Object>} Il progetto aggiornato
   * @endpoint PUT /api/progetti/:id
   */
  aggiornaProgetto: (id, progetto) =>
    axiosInstance.put(`/api/progetti/${id}`, progetto)
      .then(response => response.data.data),

  /**
   * eliminaProgetto - Elimina un progetto
   * 
   * @param {number} id - ID del progetto da eliminare
   * @returns {Promise<Object>} Risposta di conferma eliminazione
   * @endpoint DELETE /api/progetti/:id
   */
  eliminaProgetto: (id) => axiosInstance.delete(`/api/progetti/${id}`)
    .then(response => response.data),
};
