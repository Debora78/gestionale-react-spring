/**
 * ============================================================================
 * FILE: prodottiService.js
 * ============================================================================
 * Service per la gestione delle chiamate API relative ai Prodotti.
 * Incapsula tutte le operazioni CRUD verso il backend.
 * 
 * Funzioni principali:
 * - getProdotti: ottiene tutti i prodotti
 * - getProdotto: ottiene un singolo prodotto per ID
 * - creaProdotto: crea un nuovo prodotto
 * - aggiornaProdotto: modifica un prodotto esistente
 * - eliminaProdotto: rimuove un prodotto
 * 
 * @author Industriatech
 * @version 1.0
 */

import axiosInstance from "../api/axiosInstance";

/**
 * prodottiService - Oggetto che espone i metodi per le API dei prodotti
 * 
 * Ogni metodo:
 * - Usa axiosInstance per le chiamate HTTP
 * - Estrae direttamente i dati dal response (response.data.data)
 * - Gestisce i promise con .then() per essere usato con async/await nei component
 */
export const prodottiService = {
  /**
   * getProdotti - Recupera tutti i prodotti dal server
   * 
   * @returns {Promise<Array>} Lista di tutti i prodotti
   * @endpoint GET /api/prodotti
   */
  getProdotti: () => axiosInstance.get("/api/prodotti")
    .then(response => response.data.data),

  /**
   * getProdotto - Recupera un singolo prodotto per ID
   * 
   * @param {number} id - ID del prodotto da recuperare
   * @returns {Promise<Object>} Dati del prodotto
   * @endpoint GET /api/prodotti/:id
   */
  getProdotto: (id) => axiosInstance.get(`/api/prodotti/${id}`)
    .then(response => response.data.data),

  /**
   * creaProdotto - Invia un nuovo prodotto al server
   * 
   * @param {Object} prodotto - Oggetto con i dati del prodotto
   * @returns {Promise<Object>} Il prodotto creato
   * @endpoint POST /api/prodotti
   */
  creaProdotto: (prodotto) => axiosInstance.post("/api/prodotti", prodotto)
    .then(response => response.data.data),

  /**
   * aggiornaProdotto - Aggiorna un prodotto esistente
   * 
   * @param {number} id - ID del prodotto da aggiornare
   * @param {Object} prodotto - Oggetto con i nuovi dati
   * @returns {Promise<Object>} Il prodotto aggiornato
   * @endpoint PUT /api/prodotti/:id
   */
  aggiornaProdotto: (id, prodotto) =>
    axiosInstance.put(`/api/prodotti/${id}`, prodotto)
      .then(response => response.data.data),

  /**
   * eliminaProdotto - Elimina un prodotto
   * 
   * @param {number} id - ID del prodotto da eliminare
   * @returns {Promise<Object>} Risposta di conferma eliminazione
   * @endpoint DELETE /api/prodotti/:id
   */
  eliminaProdotto: (id) => axiosInstance.delete(`/api/prodotti/${id}`)
    .then(response => response.data),
};
