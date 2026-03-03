/**
 * ============================================================================
 * FILE: repartiService.js
 * ============================================================================
 * Service per la gestione delle chiamate API relative ai Reparti.
 * Incapsula tutte le operazioni CRUD verso il backend.
 * 
 * Funzioni principali:
 * - getReparti: ottiene tutti i reparti
 * - getReparto: ottiene un singolo reparto per ID
 * - creaReparto: crea un nuovo reparto
 * - aggiornaReparto: modifica un reparto esistente
 * - eliminaReparto: rimuove un reparto
 * 
 * @author Industriatech
 * @version 1.0
 */

import axiosInstance from "../api/axiosInstance";

/**
 * repartiService - Oggetto che espone i metodi per le API dei reparti
 * 
 * Ogni metodo:
 * - Usa axiosInstance per le chiamate HTTP
 * - Estrae direttamente i dati dal response (response.data.data)
 * - Gestisce i promise con .then() per essere usato con async/await nei component
 */
export const repartiService = {
  /**
   * getReparti - Recupera tutti i reparti dal server
   * 
   * @returns {Promise<Array>} Lista di tutti i reparti
   * @endpoint GET /api/reparti
   */
  getReparti: () => axiosInstance.get("/api/reparti")
    .then(response => response.data.data),

  /**
   * getReparto - Recupera un singolo reparto per ID
   * 
   * @param {number} id - ID del reparto da recuperare
   * @returns {Promise<Object>} Dati del reparto
   * @endpoint GET /api/reparti/:id
   */
  getReparto: (id) => axiosInstance.get(`/api/reparti/${id}`)
    .then(response => response.data.data),

  /**
   * creaReparto - Invia un nuovo reparto al server
   * 
   * @param {Object} reparto - Oggetto con i dati del reparto
   * @returns {Promise<Object>} Il reparto creato
   * @endpoint POST /api/reparti
   */
  creaReparto: (reparto) => axiosInstance.post("/api/reparti", reparto)
    .then(response => response.data.data),

  /**
   * aggiornaReparto - Aggiorna un reparto esistente
   * 
   * @param {number} id - ID del reparto da aggiornare
   * @param {Object} reparto - Oggetto con i nuovi dati
   * @returns {Promise<Object>} Il reparto aggiornato
   * @endpoint PUT /api/reparti/:id
   */
  aggiornaReparto: (id, reparto) =>
    axiosInstance.put(`/api/reparti/${id}`, reparto)
      .then(response => response.data.data),

  /**
   * eliminaReparto - Elimina un reparto
   * 
   * @param {number} id - ID del reparto da eliminare
   * @returns {Promise<Object>} Risposta di conferma eliminazione
   * @endpoint DELETE /api/reparti/:id
   */
  eliminaReparto: (id) => axiosInstance.delete(`/api/reparti/${id}`)
    .then(response => response.data),
};
