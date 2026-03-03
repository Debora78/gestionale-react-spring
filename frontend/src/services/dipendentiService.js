/**
 * ============================================================================
 * FILE: dipendentiService.js
 * ============================================================================
 * Service per la gestione delle chiamate API relative ai Dipendenti.
 * Incapsula tutte le operazioni CRUD verso il backend.
 * 
 * Funzioni principali:
 * - getDipendenti: ottiene tutti i dipendenti
 * - getDipendente: ottiene un singolo dipendente per ID
 * - creaDipendente: crea un nuovo dipendente
 * - aggiornaDipendente: modifica un dipendente esistente
 * - eliminaDipendente: rimuove un dipendente
 * 
 * @author Industriatech
 * @version 1.0
 */

import axiosInstance from "../api/axiosInstance";

/**
 * dipendentiService - Oggetto che espone i metodi per le API dei dipendenti
 * 
 * Ogni metodo:
 * - Usa axiosInstance per le chiamate HTTP
 * - Estrae direttamente i dati dal response (response.data.data)
 * - Gestisce i promise con .then() per essere usato con async/await nei component
 */
export const dipendentiService = {
  /**
   * getDipendenti - Recupera tutti i dipendenti dal server
   * 
   * @returns {Promise<Array>} Lista di tutti i dipendenti
   * @endpoint GET /api/dipendenti
   */
  getDipendenti: () => axiosInstance.get("/api/dipendenti")
    .then(response => response.data.data),

  /**
   * getDipendente - Recupera un singolo dipendente per ID
   * 
   * @param {number} id - ID del dipendente da recuperare
   * @returns {Promise<Object>} Dati del dipendente
   * @endpoint GET /api/dipendenti/:id
   */
  getDipendente: (id) => axiosInstance.get(`/api/dipendenti/${id}`)
    .then(response => response.data.data),

  /**
   * creaDipendente - Invia un nuovo dipendente al server
   * 
   * @param {Object} dipendente - Oggetto con i dati del dipendente
   * @returns {Promise<Object>} Il dipendente creato
   * @endpoint POST /api/dipendenti
   */
  creaDipendente: (dipendente) =>
    axiosInstance.post("/api/dipendenti", dipendente)
      .then(response => response.data.data),

  /**
   * aggiornaDipendente - Aggiorna un dipendente esistente
   * 
   * @param {number} id - ID del dipendente da aggiornare
   * @param {Object} dipendente - Oggetto con i nuovi dati
   * @returns {Promise<Object>} Il dipendente aggiornato
   * @endpoint PUT /api/dipendenti/:id
   */
  aggiornaDipendente: (id, dipendente) =>
    axiosInstance.put(`/api/dipendenti/${id}`, dipendente)
      .then(response => response.data.data),

  /**
   * eliminaDipendente - Elimina un dipendente
   * 
   * @param {number} id - ID del dipendente da eliminare
   * @returns {Promise<Object>} Risposta di conferma eliminazione
   * @endpoint DELETE /api/dipendenti/:id
   */
  eliminaDipendente: (id) => axiosInstance.delete(`/api/dipendenti/${id}`)
    .then(response => response.data),
};
