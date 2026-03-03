/**
 * ============================================================================
 * FILE: form.js
 * ============================================================================
 * Modulo che definisce gli schema iniziali per i form dell'applicazione.
 * Contiene i valori di default per ogni entità del gestionale.
 * 
 * Funzioni principali:
 * - Definisce la struttura dei dati per ogni form
 * - Fornisce valori iniziali coerenti per tipo di dato
 * - Utilizzato per resettare i form dopo l'invio
 * 
 * @author Industriatech
 * @version 1.0
 */

/**
 * prodottoFormSchema - Schema per il form Prodotti
 * 
 * @property {string} titolo - Nome del prodotto (vuoto di default)
 * @property {string} descrizione - Descrizione testuale (vuota di default)
 * @property {number} prezzo - Prezzo in euro (0 di default)
 * @property {number} quantitaMagazzino - Quantità disponibile (0 di default)
 * @property {string} urlImmagine - URL dell'immagine (vuoto di default)
 * @property {boolean} disponibile - Stato disponibilità (true di default)
 */
export const prodottoFormSchema = {
    titolo: "",                    // Stringa vuota per input testo
    descrizione: "",               // Stringa vuota per textarea
    prezzo: 0,                     // Numero per input number
    quantitaMagazzino: 0,          // Numero intero per magazzino
    urlImmagine: "",               // Stringa vuota per URL
    disponibile: true,             // Booleano per checkbox (default: checked)
};

/**
 * dipendenteFormSchema - Schema per il form Dipendenti
 * 
 * @property {string} nome - Nome del dipendente
 * @property {string} cognome - Cognome del dipendente
 * @property {string} email - Indirizzo email (unico)
 * @property {string} ruolo - Ruolo aziendale
 * @property {number} stipendio - Retribuzione in euro
 * @property {string} dataAssunzione - Data di assunzione (YYYY-MM-DD)
 * @property {number|null} repartoId - ID del reparto di appartenenza
 */
export const dipendenteFormSchema = {
    nome: "",                      // Stringa vuota per input testo
    cognome: "",                   // Stringa vuota per input testo
    email: "",                     // Stringa vuota per input email
    ruolo: "",                     // Stringa vuota per ruolo
    stipendio: 0,                  // Numero per stipendio
    dataAssunzione: "",            // Stringa vuota per input date
    repartoId: null,               // Null per select (nessun reparto selezionato)
};

/**
 * progettoFormSchema - Schema per il form Progetti
 * 
 * @property {string} nome - Nome del progetto
 * @property {number} budget - Budget allocato in euro
 * @property {string} dataInizio - Data di inizio (YYYY-MM-DD)
 * @property {string} dataFine - Data di fine prevista (YYYY-MM-DD)
 * @property {number|null} repartoId - ID del reparto responsabile
 * @property {Array<number>} dipendentiId - Lista ID dipendenti assegnati
 */
export const progettoFormSchema = {
    nome: "",                      // Stringa vuota per input testo
    budget: 0,                     // Numero per budget
    dataInizio: "",                // Stringa vuota per input date
    dataFine: "",                  // Stringa vuota per input date
    repartoId: null,               // Null per select (nessun reparto)
    dipendentiId: [],              // Array vuoto per multi-select
};

/**
 * repartoFormSchema - Schema per il form Reparti (Categorie)
 * 
 * @property {string} nome - Nome del reparto (unico)
 * @property {string} descrizione - Descrizione delle attività
 */
export const repartoFormSchema = {
    nome: "",                      // Stringa vuota per input testo
    descrizione: "",               // Stringa vuota per textarea
};
