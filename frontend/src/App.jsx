/**
 * ============================================================================
 * FILE: App.jsx
 * ============================================================================
 * Componente principale dell'applicazione Gestionale.
 * Definisce la struttura delle rotte e il layout dell'applicazione.
 * 
 * Funzioni principali:
 * - Configura il routing per tutte le pagine dell'applicazione
 * - Utilizza Layout come contenitore comune per tutte le pagine
 * - Definisce le 4 pagine principali: Prodotti, Reparti, Dipendenti, Progetti
 * 
 * @author Industriatech
 * @version 1.0
 */

import Prodotti from "./pages/Prodotti";
import Reparti from "./pages/Reparti";
import Dipendenti from "./pages/Dipendenti";
import Progetti from "./pages/Progetti";

import { Routes, Route } from "react-router";
import Layout from "./components/Layout";

/**
 * Componente App
 * 
 * Definisce la struttura delle rotte dell'applicazione:
 * - Route "/" (root): utilizza Layout come componente padre
 * - Route "/prodotti": renderizza la pagina Prodotti
 * - Route "/reparti": renderizza la pagina Reparti
 * - Route "/dipendenti": renderizza la pagina Dipendenti
 * - Route "/progetti": renderizza la pagina Progetti
 * 
 * @returns {JSX.Element} La struttura delle rotte dell'applicazione
 */
function App() {
  return (
    <Routes>
      {/* 
        Route padre con Layout: tutte le rotte figlie 
        verranno renderizzate all'interno del Layout 
      */}
      <Route path="/" element={<Layout />}>
        {/* Rotta per la gestione dei prodotti */}
        <Route path="prodotti" element={<Prodotti />} />
        
        {/* Rotta per la gestione dei reparti aziendali */}
        <Route path="reparti" element={<Reparti />} />
        
        {/* Rotta per la gestione dei dipendenti */}
        <Route path="dipendenti" element={<Dipendenti />} />
        
        {/* Rotta per la gestione dei progetti aziendali */}
        <Route path="progetti" element={<Progetti />} />
      </Route>
    </Routes>
  );
}

export default App;
