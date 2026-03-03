/**
 * ============================================================================
 * FILE: Dipendenti.jsx
 * ============================================================================
 * Pagina di gestione dei Dipendenti dell'applicazione Gestionale.
 * Permette di visualizzare, aggiungere, modificare ed eliminare dipendenti.
 * 
 * Funzioni principali:
 * - Visualizza lista dipendenti in tabella
 * - Form per aggiunta/modifica dipendente
 * - Gestione stato di loading ed errori
 * - Select per associazione reparto
 * - Gestione relazioni dipendente-reparto
 * 
 * @author Industriatech
 * @version 1.0
 */

import { useEffect, useState, useCallback } from "react";
import { dipendentiService } from "../services/dipendentiService";
import { repartiService } from "../services/repartiService";
import { dipendenteFormSchema } from "../data/form";

/**
 * Componente Dipendenti
 * 
 * Gestisce l'intera CRUD dei dipendenti con:
 * - State per dipendenti, reparti, form, loading, error
 * - Effetti per caricamento iniziale dati
 * - Handler per form submit, modifica, elimina
 * 
 * @returns {JSX.Element} La pagina di gestione dipendenti
 */
const Dipendenti = () => {
  // ==========================================================================
  // STATE - Gestione dello stato del componente
  // ==========================================================================
  
  /** dipendenti: Array di tutti i dipendenti caricati dal backend */
  const [dipendenti, setDipendenti] = useState([]);
  
  /** reparti: Array di tutti i reparti (per la select del form) */
  const [reparti, setReparti] = useState([]);
  
  /** formDipendente: Stato corrente del form (basato su dipendenteFormSchema) */
  const [formDipendente, setFormDipendente] = useState(dipendenteFormSchema);
  
  /** modificaId: ID del dipendente in modifica, null se modalità aggiunta */
  const [modificaId, setModificaId] = useState(null);
  
  /** loading: true durante il caricamento dati dal backend */
  const [loading, setLoading] = useState(true);
  
  /** error: Messaggio di errore da visualizzare all'utente */
  const [error, setError] = useState(null);

  // ==========================================================================
  // FUNZIONI DI CARICAMENTO DATI
  // ==========================================================================

  /**
   * caricaDati - Funzione per caricare dipendenti e reparti dal backend
   * 
   * Usata con useCallback per stabilizzare il riferimento e prevenire
   * re-render multipli del componente.
   * 
   * Carica due entità separate:
   * 1. Tutti i dipendenti (per la tabella)
   * 2. Tutti i reparti (per la select del form)
   * 
   * Gestione errori:
   * - ERR_NETWORK: backend non raggiungibile
   * - err.response: errore HTTP dal server
   */
  const caricaDati = useCallback(() => {
    setLoading(true);
    setError(null);

    // Carica tutti i dipendenti
    dipendentiService
      .getDipendenti()
      .then((data) => {
        setDipendenti(data);
        setLoading(false);
      })
      .catch((err) => {
        console.error("Errore nel caricamento dipendenti:", err);
        if (err.code === 'ERR_NETWORK') {
          setError("Backend non raggiungibile. Assicurati che il server sia avviato su http://localhost:8081");
        } else if (err.response) {
          setError("Impossibile caricare i dipendenti: " + (err.response?.data?.message || "Errore di connessione"));
        }
        setLoading(false);
      });

    // Carica tutti i reparti (per il select)
    repartiService
      .getReparti()
      .then((data) => {
        setReparti(data);
      })
      .catch((err) => {
        console.error("Errore nel caricamento reparti:", err);
      });
  }, []);

  /**
   * useEffect - Carica dipendenti e reparti al montaggio del componente
   * 
   * Dipendenza: [caricaDati] - viene eseguito quando cambia la funzione
   */
  useEffect(() => {
    caricaDati();
  }, [caricaDati]);

  // ==========================================================================
  // HANDLER - Gestori eventi
  // ==========================================================================

  /**
   * gestisciField - Gestisce il cambiamento dei campi del form
   * 
   * @param {Event} event - Evento di change dell'input
   * 
   * Logica:
   * - Per checkbox: usa il valore checked
   * - Per altri input: usa il valore value
   */
  const gestisciField = (event) => {
    const { name, value, type, checked } = event.target;
    setFormDipendente((prev) => ({
      ...prev,
      [name]: type === "checkbox" ? checked : value,
    }));
  };

  /**
   * gestisciSalvaDipendente - Gestisce l'invio del form
   * 
   * @param {Event} event - Evento di submit del form
   * 
   * Logica:
   * - Se modificaId è presente: aggiorna dipendente esistente (PUT)
   * - Se modificaId è null: crea nuovo dipendente (POST)
   * - Converte stipendio in numero float
   * - Gestisce repartoId (può essere null)
   */
  const gestisciSalvaDipendente = (event) => {
    event.preventDefault();

    const datiDipendente = {
      ...formDipendente,
      stipendio: parseFloat(formDipendente.stipendio),
      repartoId: formDipendente.repartoId || null,
    };

    if (modificaId) {
      // Modalità modifica
      dipendentiService
        .aggiornaDipendente(modificaId, datiDipendente)
        .then(() => {
          alert("Dipendente aggiornato con successo!");
          setFormDipendente(dipendenteFormSchema);
          setModificaId(null);
          caricaDati();
        })
        .catch((err) => {
          console.error("Errore nell'aggiornamento:", err);
          alert("Errore nell'aggiornamento del dipendente");
        });
    } else {
      // Modalità aggiunta
      dipendentiService
        .creaDipendente(datiDipendente)
        .then(() => {
          alert("Dipendente aggiunto con successo!");
          setFormDipendente(dipendenteFormSchema);
          caricaDati();
        })
        .catch((err) => {
          console.error("Errore nell'inserimento:", err);
          alert("Errore nell'inserimento del dipendente");
        });
    }
  };

  /**
   * gestisciModifica - Prepara il form per modificare un dipendente
   * 
   * @param {Object} dipendente - Oggetto dipendente da modificare
   * 
   * Popola il form con i dati del dipendente selezionato
   * e imposta modificaId per attivare la modalità modifica.
   */
  const gestisciModifica = (dipendente) => {
    setFormDipendente({
      nome: dipendente.nome,
      cognome: dipendente.cognome,
      email: dipendente.email,
      ruolo: dipendente.ruolo || "",
      stipendio: dipendente.stipendio,
      dataAssunzione: dipendente.dataAssunzione || "",
      repartoId: dipendente.repartoId || null,
    });
    setModificaId(dipendente.id);
    window.scrollTo({ top: 0, behavior: "smooth" });
  };

  /**
   * gestisciElimina - Elimina un dipendente dopo conferma
   * 
   * @param {number} id - ID del dipendente da eliminare
   * 
   * Mostra conferma con window.confirm prima di procedere.
   */
  const gestisciElimina = (id) => {
    if (window.confirm("Sei sicuro di voler eliminare questo dipendente?")) {
      dipendentiService
        .eliminaDipendente(id)
        .then(() => {
          alert("Dipendente eliminato con successo!");
          caricaDati();
        })
        .catch((err) => {
          console.error("Errore nell'eliminazione:", err);
          alert("Errore nell'eliminazione del dipendente");
        });
    }
  };

  /**
   * annullaModifica - Annulla la modifica in corso
   * 
   * Resetta il form allo schema iniziale e rimuove modificaId.
   */
  const annullaModifica = () => {
    setFormDipendente(dipendenteFormSchema);
    setModificaId(null);
  };

  // ==========================================================================
  // RENDER - Rendering del componente
  // ==========================================================================
  return (
    <div className="page-container">
      {/** Header della pagina con titolo e sottotitolo */}
      <div className="page-header">
        <h1>👥 Gestione Dipendenti</h1>
        <p className="page-subtitle">Gestisci il personale della tua azienda</p>
      </div>

      {/** Visualizza messaggio di errore se presente */}
      {error && <div className="alert alert-error">{error}</div>}

      {/** Griglia con form a sinistra e lista a destra */}
      <div className="content-grid">
        {/** FORM CARD - Scheda per aggiunta/modifica dipendente */}
        <div className="form-card">
          <h2>{modificaId ? "✏️ Modifica Dipendente" : "➕ Aggiungi Nuovo Dipendente"}</h2>
          <form onSubmit={gestisciSalvaDipendente}>
            {/** Riga con Nome e Cognome */}
            <div className="form-row">
              <div className="form-group">
                <label htmlFor="nome">Nome *</label>
                <input
                  id="nome"
                  type="text"
                  name="nome"
                  placeholder="Inserisci il nome"
                  className="form-input"
                  onChange={gestisciField}
                  value={formDipendente.nome}
                  required
                />
              </div>

              <div className="form-group">
                <label htmlFor="cognome">Cognome *</label>
                <input
                  id="cognome"
                  type="text"
                  name="cognome"
                  placeholder="Inserisci il cognome"
                  className="form-input"
                  onChange={gestisciField}
                  value={formDipendente.cognome}
                  required
                />
              </div>
            </div>

            {/** Riga con Email e Ruolo */}
            <div className="form-row">
              <div className="form-group">
                <label htmlFor="email">Email *</label>
                <input
                  id="email"
                  type="email"
                  name="email"
                  placeholder="email@azienda.it"
                  className="form-input"
                  onChange={gestisciField}
                  value={formDipendente.email}
                  required
                />
              </div>

              <div className="form-group">
                <label htmlFor="ruolo">Ruolo</label>
                <input
                  id="ruolo"
                  type="text"
                  name="ruolo"
                  placeholder="Es. Sviluppatore, Manager..."
                  className="form-input"
                  onChange={gestisciField}
                  value={formDipendente.ruolo}
                />
              </div>
            </div>

            {/** Riga con Stipendio e Data Assunzione */}
            <div className="form-row">
              <div className="form-group">
                <label htmlFor="stipendio">Stipendio (€) *</label>
                <input
                  id="stipendio"
                  type="number"
                  name="stipendio"
                  min={0}
                  step={0.01}
                  placeholder="0.00"
                  className="form-input"
                  onChange={gestisciField}
                  value={formDipendente.stipendio}
                  required
                />
              </div>

              <div className="form-group">
                <label htmlFor="dataAssunzione">Data Assunzione *</label>
                <input
                  id="dataAssunzione"
                  type="date"
                  name="dataAssunzione"
                  className="form-input"
                  onChange={gestisciField}
                  value={formDipendente.dataAssunzione}
                  required
                />
              </div>
            </div>

            {/** Select per associazione Reparto */}
            <div className="form-group">
              <label htmlFor="repartoId">Reparto di appartenenza</label>
              <select
                id="repartoId"
                name="repartoId"
                className="form-input"
                onChange={gestisciField}
                value={formDipendente.repartoId || ""}
              >
                <option value="">-- Seleziona un reparto --</option>
                {reparti.map((reparto) => (
                  <option key={reparto.id} value={reparto.id}>
                    {reparto.nome}
                  </option>
                ))}
              </select>
            </div>

            {/** Pulsanti Azione - Submit e Annulla */}
            <div className="form-actions">
              <button type="submit" className="btn btn-primary">
                {modificaId ? "💾 Aggiorna" : "➕ Aggiungi"}
              </button>
              {modificaId && (
                <button
                  type="button"
                  onClick={annullaModifica}
                  className="btn btn-secondary"
                >
                  ❌ Annulla
                </button>
              )}
            </div>
          </form>
        </div>

        {/** LIST CARD - Scheda con lista dipendenti */}
        <div className="list-card">
          <h2>📋 Lista Dipendenti</h2>
          
          {/** Stato di caricamento */}
          {loading ? (
            <div className="loading">
              <div className="loading-spinner"></div>
              <p>Caricamento dipendenti in corso...</p>
            </div>
          ) : error ? (
            {/** Stato di errore con pulsante retry */}
            <div className="alert alert-error">
              <p>⚠️ {error}</p>
              <button onClick={caricaDati} className="btn btn-primary" style={{marginTop: '10px'}}>
                🔄 Riprova
              </button>
            </div>
          ) : dipendenti.length === 0 ? (
            {/** Stato vuoto - nessun dipendente */}
            <div className="empty-state">
              <p>Nessun dipendente presente</p>
            </div>
          ) : (
            {/** Tabella dati con lista dipendenti */}
            <div className="table-container">
              <table className="data-table">
                <thead>
                  <tr>
                    <th>Nome</th>
                    <th>Cognome</th>
                    <th>Email</th>
                    <th>Ruolo</th>
                    <th>Stipendio</th>
                    <th>Reparto</th>
                    <th>Azioni</th>
                  </tr>
                </thead>
                <tbody>
                  {/** Mappa ogni dipendente in una riga della tabella */}
                  {dipendenti.map((dipendente) => (
                    <tr key={dipendente.id}>
                      <td>{dipendente.nome}</td>
                      <td>{dipendente.cognome}</td>
                      <td>{dipendente.email}</td>
                      <td>{dipendente.ruolo || "-"}</td>
                      <td>€ {dipendente.stipendio.toFixed(2)}</td>
                      <td>
                        {dipendente.repartoNome || dipendente.repartoId
                          ? "Reparto #" + (dipendente.repartoId || "N/A")
                          : "-"}
                      </td>
                      <td className="actions-cell">
                        {/** Pulsanti Modifica ed Elimina */}
                        <button
                          onClick={() => gestisciModifica(dipendente)}
                          className="btn-icon btn-edit"
                          title="Modifica"
                        >
                          ✏️
                        </button>
                        <button
                          onClick={() => gestisciElimina(dipendente.id)}
                          className="btn-icon btn-delete"
                          title="Elimina"
                        >
                          🗑️
                        </button>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

export default Dipendenti;
