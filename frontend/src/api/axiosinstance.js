/**
 * ============================================================================
 * FILE: axiosinstance.js
 * ============================================================================
 * Modulo che configura e esporta l'istanza di Axios per le chiamate API.
 * Centralizza la configurazione della connessione al backend.
 * 
 * Funzioni principali:
 * - Crea un'istanza di Axios con configurazione predefinita
 * - Imposta l'URL base per tutte le richieste HTTP
 * - Permette di gestire centralmente timeout, header, ecc.
 * 
 * @author Industriatech
 * @version 1.0
 */

import axios from "axios";

/**
 * axiosInstance - Istanza configurata di Axios
 * 
 * Configurazione:
 * - baseURL: URL base del backend Spring Boot (localhost:8081)
 * - Tutte le chiamate relative useranno questo prefisso automaticamente
 * 
 * Vantaggi dell'uso di un'istanza:
 * - Evita di ripetere l'URL base in ogni chiamata
 * - Permette di aggiungere interceptor globali (es. per auth token)
 * - Centralizza la gestione degli errori HTTP
 * 
 * @example
 * // Utilizzo nei service:
 * axiosInstance.get("/api/dipendenti") 
 * // equivale a: http://localhost:8081/api/dipendenti
 */
const axiosInstance = axios.create({
  baseURL: "http://localhost:8081",  // Backend Spring Boot su porta 8081
});

export default axiosInstance;
