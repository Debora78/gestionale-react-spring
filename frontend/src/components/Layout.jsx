/**
 * ============================================================================
 * FILE: Layout.jsx
 * ============================================================================
 * Componente Layout principale dell'applicazione.
 * Gestisce la struttura con sidebar di navigazione e contenuto principale.
 * 
 * Funzioni principali:
 * - Sidebar laterale con menu di navigazione
 * - Pulsante per espandere/collassare la sidebar
 * - Outlet per il rendering delle pagine figlie (routing annidato)
 * - Evidenziazione della pagina attiva nel menu
 * 
 * @author Industriatech
 * @version 1.0
 */

import { Link, Outlet, useLocation } from "react-router";
import { useState } from "react";

/**
 * Componente Layout
 * 
 * Struttura principale dell'applicazione con:
 * - Sidebar laterale fissa con menu di navigazione
 * - Area contenuto principale che cambia in base alla rotta
 * - Stato per gestire l'apertura/chiusura della sidebar
 * 
 * @returns {JSX.Element} Il layout dell'applicazione
 */
const Layout = () => {
  // useLocation: hook per ottenere la posizione corrente (URL)
  const location = useLocation();
  
  // Stato per gestire l'apertura/chiusura della sidebar (default: aperta)
  const [sidebarOpen, setSidebarOpen] = useState(true);

  /**
   * menuItems - Configurazione delle voci del menu
   * 
   * Array di oggetti che definisce:
   * - path: il percorso della rotta
   * - label: il testo visualizzato nel menu
   * - icon: l'icona emoji associata
   */
  const menuItems = [
    { path: "/prodotti", label: "Prodotti", icon: "📦" },
    { path: "/reparti", label: "Reparti", icon: "🏢" },
    { path: "/dipendenti", label: "Dipendenti", icon: "👥" },
    { path: "/progetti", label: "Progetti", icon: "📊" },
  ];

  return (
    <div id="main">
      {/** 
       * SIDEBAR - Menu di navigazione laterale
       * Classe dinamica: "open" o "closed" in base allo stato sidebarOpen
       */}
      <div id="sidebar" className={sidebarOpen ? "open" : "closed"}>
        
        {/** Header della sidebar con titolo e versione */}
        <div className="sidebar-header">
          <div className="sidebar-title">
            <span>🏭</span>
            {/* Mostra il testo solo se sidebar è aperta */}
            {sidebarOpen && <span>Gestionale</span>}
          </div>
          {sidebarOpen && <div className="sidebar-subtitle">Industriatech v1.0</div>}
        </div>

        {/** 
         * Barra di navigazione con i link alle pagine
         * Mappa l'array menuItems per generare i link dinamicamente
         */}
        <nav className="navigation-bar">
          {menuItems.map((item) => (
            <Link
              key={item.path}
              to={item.path}
              // Classe "active" se il percorso corrente corrisponde
              className={location.pathname === item.path ? "active" : ""}
              // Tooltip con il label quando sidebar è chiusa
              title={!sidebarOpen ? item.label : ""}
            >
              <span className="menu-icon">{item.icon}</span>
              {/* Mostra il testo solo se sidebar è aperta */}
              {sidebarOpen && <span className="menu-label">{item.label}</span>}
            </Link>
          ))}
        </nav>

        {/* 
         * Pulsante toggle per espandere/collassare la sidebar
         * onClick: inverte lo stato sidebarOpen
         */}
        <button
          className="sidebar-toggle"
          onClick={() => setSidebarOpen(!sidebarOpen)}
          title={sidebarOpen ? "Chiudi menu" : "Apri menu"}
        >
          {/* Freccia sinistra/destra in base allo stato */}
          {sidebarOpen ? "◀" : "▶"}
        </button>
      </div>

      {/**
       * CONTENT - Area contenuto principale
       * 
       * Outlet: componente di React Router che renderizza il contenuto
       * delle rotte interne (figlie) definite nel padre.
       * 
       * Classi dinamiche:
       * - "sidebar-open": quando la sidebar è espansa
       * - "sidebar-closed": quando la sidebar è collassata
       */}
      <div id="content" className={sidebarOpen ? "sidebar-open" : "sidebar-closed"}>
        <Outlet />
      </div>
    </div>
  );
};

export default Layout;
