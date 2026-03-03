/**
 * ============================================================================
 * FILE: main.jsx
 * ============================================================================
 * Punto di ingresso principale dell'applicazione React.
 * Questo file inizializza l'applicazione e la monta nel DOM.
 * 
 * Funzioni principali:
 * - Importa e configura React Router per la navigazione
 * - Importa gli stili globali
 * - Renderizza il componente App all'interno di StrictMode
 * 
 * @author Industriatech
 * @version 1.0
 */

import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import { BrowserRouter } from "react-router";
import './styles/index.css'
import App from './App.jsx'

/**
 * createRoot - Crea la radice dell'applicazione React
 * 
 * Seleziona l'elemento con id="root" nel file index.html
 * e crea un root per il rendering dei componenti React.
 * 
 * StrictMode: wrapper di sviluppo che attiva controlli aggiuntivi
 * per individuare potenziali problemi nell'applicazione.
 * 
 * BrowserRouter: abilita il routing basato sulla history del browser.
 */
createRoot(document.getElementById('root')).render(
  <StrictMode>
    <BrowserRouter>
      <App />
    </BrowserRouter>
  </StrictMode>,
)
