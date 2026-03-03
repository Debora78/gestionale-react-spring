/**
 * ============================================================================
 * FILE: Progetti.jsx
 * ============================================================================
 * Pagina di gestione dei Progetti dell'applicazione Gestionale.
 * Permette di visualizzare, aggiungere, modificare ed eliminare progetti.
 * 
 * Funzioni principali:
 * - Visualizza lista progetti in tabella
 * - Form per aggiunta/modifica progetto
 * - Gestione stato di loading ed errori
 * - Select per associazione reparto
 * - Multi-select per assegnazione dipendenti (Ctrl+click)
 * - Gestione relazioni progetto-reparto-dipendenti
 * 
 * Particolarità:
 * - Relazione molti-a-molti con dipendenti (tabella di join)
 * - Multi-select per selezionare più dipendenti contemporaneamente
 * 
 * @author Industriatech
 * @version 1.0
 */

import { useEffect, useState, useCallback } from "react";
import { progettiService } from "../services/progettiService";
import { repartiService } from "../services/repartiService";
import { dipendentiService } from "../services/dipendentiService";
import { progettoFormSchema } from "../data/form";

/**
 * Componente Progetti
 * 
 * Gestisce l'intera CRUD dei progetti con:
 * - State per progetti, reparti, dipendenti, form, loading, error
 * - Effetti per caricamento iniziale dati (3 entità separate)
 * - Handler per form submit, modifica, elimina
 * - Gestione multi-select per dipendenti
 * 
 * @returns {JSX.Element} La pagina di gestione progetti
 */
const Progetti = () => {
  // ==========================================================================
  // STATE - Gestione dello stato del componente
  // ==========================================================================
  
  /** progetti: Array di tutti i progetti caricati dal backend */
  const [progetti, setProgetti] = useState([]);
  
  /** reparti: Array di tutti i reparti (per la select del form) */
  const [reparti, setReparti] = useState([]);
  
  /** dipendenti: Array di tutti i dipendenti (per il multi-select) */
  const [dipendenti, setDipendenti] = useState([]);
  
  /** formProgetto: Stato corrente del form (basato su progettoFormSchema) */
  const [formProgetto, setFormProgetto] = useState(progettoFormSchema);
  
  /** modificaId: ID del progetto in modifica, null se modalità aggiunta */
  const [modificaId, setModificaId] = useState(null);
  
  /** loading: true durante il caricamento dati dal backend */
  const [loading, setLoading] = useState(true);
  
  /** error: Messaggio di errore da visualizzare all'utente */
  const [error, setError] = useState(null);

  // ==========================================================================
  // FUNZIONI DI CARICAMENTO DATI
  // ==========================================================================

  /**
   * caricaDati - Funzione per caricare progetti, reparti e dipendenti
   * 
   * Usata con useCallback per stabilizzare il riferimento e prevenire
   * re-render multipli del componente.
   * 
   * Carica tre entità separate:
   * 1. Tutti i progetti (per la tabella)
   * 2. Tutti i reparti (per la select del reparto responsabile)
   * 3. Tutti i dipendenti (per il multi-select assegnazione)
   * 
   * Gestione errori:
   * - ERR_NETWORK: backend non raggiungibile
   * - err.response: errore HTTP dal server
   */
  const caricaDati = useCallback(() => {
    setLoading(true);
    setError(null);

    // Carica tutti i progetti
    progettiService
      .getProgetti()
      .then((data) => {
        setProgetti(data);
        setLoading(false);
      })
      .catch((err) => {
        console.error("Errore nel caricamento progetti:", err);
        if (err.code === 'ERR_NETWORK') {
          setError("Backend non raggiungibile. Assicurati che il server sia avviato su http://localhost:8081");
        } else if (err.response) {
          setError("Impossibile caricare i progetti: " + (err.response?.data?.message || "Errore di connessione"));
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

    // Carica tutti i dipendenti (per il multi-select)
    dipendentiService
      .getDipendenti()
      .then((data) => {
        setDipendenti(data);
      })
      .catch((err) => {
        console.error("Errore nel caricamento dipendenti:", err);
      });
  }, []);

  /**
   * useEffect - Carica tutti i dati al montaggio del componente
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
   * @param {Event} event - Evento di change dell'input/select
   * 
   * Gestisce tutti i campi tranne il multi-select dei dipendenti.
   */
  const gestisciField = (event) => {
    const { name, value, type } = event.target;
    setFormProgetto((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  /**
   * gestisciDipendenti - Gestisce il cambiamento del multi-select dipendenti
   * 
   * @param {Event} event - Evento di change del select multiplo
   * 
   * Particolarità:
   * - Il select ha l'attributo "multiple"
   * - L'utente può selezionare più opzioni tenendo premuto Ctrl (o Cmd su Mac)
   * - Array.from() converte la NodeList in array
   * - Number() converte le stringhe in numeri
   */
  const gestisciDipendenti = (event) => {
    const selectedOptions = Array.from(event.target.selectedOptions, (option) =>
      Number(option.value)
    );
    setFormProgetto((prev) => ({
      ...prev,
      dipendentiId: selectedOptions,
    }));
  };

  /**
   * gestisciSalvaProgetto - Gestisce l'invio del form
   * 
   * @param {Event} event - Evento di submit del form
   * 
   * Logica:
   * - Se modificaId è presente: aggiorna progetto esistente (PUT)
   * - Se modificaId è null: crea nuovo progetto (POST)
   * - Converte budget in numero float
   * - Gestisce repartoId (può essere null)
   * - Gestisce dipendentiId (array di ID)
   */
  const gestisciSalvaProgetto = (event) => {
    event.preventDefault();

    const datiProgetto = {
      ...formProgetto,
      budget: parseFloat(formProgetto.budget),
      repartoId: formProgetto.repartoId || null,
      dipendentiId: formProgetto.dipendentiId || [],
    };

    if (modificaId) {
      // Modalità modifica
      progettiService
        .aggiornaProgetto(modificaId, datiProgetto)
        .then(() => {
          alert("Progetto aggiornato con successo!");
          setFormProgetto(progettoFormSchema);
          setModificaId(null);
          caricaDati();
        })
        .catch((err) => {
          console.error("Errore nell'aggiornamento:", err);
          alert("Errore nell'aggiornamento del progetto");
        });
    } else {
      // Modalità aggiunta
      progettiService
        .creaProgetto(datiProgetto)
        .then(() => {
          alert("Progetto aggiunto con successo!");
          setFormProgetto(progettoFormSchema);
          caricaDati();
        })
        .catch((err) => {
          console.error("Errore nell'inserimento:", err);
          alert("Errore nell'inserimento del progetto");
        });
    }
  };

  /**
   * gestisciModifica - Prepara il form per modificare un progetto
   * 
   * @param {Object} progetto - Oggetto progetto da modificare
   * 
   * Popola il form con i dati del progetto selezionato
   * e imposta modificaId per attivare la modalità modifica.
   */
  const gestisciModifica = (progetto) => {
    setFormProgetto({
      nome: progetto.nome,
      budget: progetto.budget,
      dataInizio: progetto.dataInizio || "",
      dataFine: progetto.dataFine || "",
      repartoId: progetto.repartoId || null,
      dipendentiId: progetto.dipendentiId || [],
    });
    setModificaId(progetto.id);
    window.scrollTo({ top: 0, behavior: "smooth" });
  };

  /**
   * gestisciElimina - Elimina un progetto dopo conferma
   * 
   * @param {number} id - ID del progetto da eliminare
   * 
   * Mostra conferma con window.confirm prima di procedere.
   */
  const gestisciElimina = (id) => {
    if (window.confirm("Sei sicuro di voler eliminare questo progetto?")) {
      progettiService
        .eliminaProgetto(id)
        .then(() => {
          alert("Progetto eliminato con successo!");
          caricaDati();
        })
        .catch((err) => {
          console.error("Errore nell'eliminazione:", err);
          alert("Errore nell'eliminazione del progetto");
        });
    }
  };

  /**
   * annullaModifica - Annulla la modifica in corso
   * 
   * Resetta il form allo schema iniziale e rimuove modificaId.
   */
  const annullaModifica = () => {
    setFormProgetto(progettoFormSchema);
    setModificaId(null);
  };

  // ==========================================================================
  // RENDER - Rendering del componente
  // ==========================================================================
  return (
    <div className="page-container">
      {/** Header della pagina con titolo e sottotitolo */}
      <div className="page-header">
        <h1>📊 Gestione Progetti</h1>
        <p className="page-subtitle">Pianifica e monitora i progetti aziendali</p>
      </div>

      {/** Visualizza messaggio di errore se presente */}
      {error && <div className="alert alert-error">{error}</div>}

      {/** Griglia con form a sinistra e lista a destra */}
      <div className="content-grid">
        {/** FORM CARD - Scheda per aggiunta/modifica progetto */}
        <div className="form-card">
          <h2>{modificaId ? "✏️ Modifica Progetto" : "➕ Aggiungi Nuovo Progetto"}</h2>
          <form onSubmit={gestisciSalvaProgetto}>
            {/** Campo Nome Progetto - Input testo obbligatorio */}
            <div className="form-group">
              <label htmlFor="nome">Nome Progetto *</label>
              <input
                id="nome"
                type="text"
                name="nome"
                placeholder="Inserisci il nome del progetto"
                className="form-input"
                onChange={gestisciField}
                value={formProgetto.nome}
                required
              />
            </div>

            {/** Riga con Budget e Select Reparto Responsabile */}
            <div className="form-row">
              <div className="form-group">
                <label htmlFor="budget">Budget (€) *</label>
                <input
                  id="budget"
                  type="number"
                  name="budget"
                  min={0}
                  step={0.01}
                  placeholder="0.00"
                  className="form-input"
                  onChange={gestisciField}
                  value={formProgetto.budget}
                  required
                />
              </div>

              <div className="form-group">
                <label htmlFor="repartoId">Reparto Responsabile</label>
                <select
                  id="repartoId"
                  name="repartoId"
                  className="form-input"
                  onChange={gestisciField}
                  value={formProgetto.repartoId || ""}
                >
                  <option value="">-- Seleziona un reparto --</option>
                  {reparti.map((reparto) => (
                    <option key={reparto.id} value={reparto.id}>
                      {reparto.nome}
                    </option>
                  ))}
                </select>
              </div>
            </div>

            {/** Riga con Date Inizio e Fine */}
            <div className="form-row">
              <div className="form-group">
                <label htmlFor="dataInizio">Data Inizio *</label>
                <input
                  id="dataInizio"
                  type="date"
                  name="dataInizio"
                  className="form-input"
                  onChange={gestisciField}
                  value={formProgetto.dataInizio}
                  required
                />
              </div>

              <div className="form-group">
                <label htmlFor="dataFine">Data Fine</label>
                <input
                  id="dataFine"
                  type="date"
                  name="dataFine"
                  className="form-input"
                  onChange={gestisciField}
                  value={formProgetto.dataFine}
                />
              </div>
            </div>

            {/** Multi-select per Assegnazione Dipendenti */}
            <div className="form-group">
              <label htmlFor="dipendentiId">Dipendenti Assegnati</label>
              <select
                id="dipendentiId"
                name="dipendentiId"
                className="form-input"
                multiple
                onChange={gestisciDipendenti}
                value={formProgetto.dipendentiId?.map(String) || []}
                size={5}
              >
                {dipendenti.map((dipendente) => (
                  <option key={dipendente.id} value={dipendente.id}>
                    {dipendente.nome} {dipendente.cognome} - {dipendente.ruolo || "Nessun ruolo"}
                  </option>
                ))}
              </select>
              <small className="form-hint">
                Tieni premuto Ctrl (o Cmd su Mac) per selezionare più dipendenti
              </small>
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

        {/** LIST CARD - Scheda con lista progetti */}
        <div className="list-card">
          <h2>📋 Lista Progetti</h2>
          
          {/** Stato di caricamento */}
          {loading ? (
            <div className="loading">
              <div className="loading-spinner"></div>
              <p>Caricamento progetti in corso...</p>
            </div>
          ) : error ? (
            {/** Stato di errore con pulsante retry */}
            <div className="alert alert-error">
              <p>⚠️ {error}</p>
              <button onClick={caricaDati} className="btn btn-primary" style={{marginTop: '10px'}}>
                🔄 Riprova
              </button>
            </div>
          ) : progetti.length === 0 ? (
            {/** Stato vuoto - nessun progetto */}
            <div className="empty-state">
              <p>Nessun progetto presente</p>
            </div>
          ) : (
            {/** Tabella dati con lista progetti */}
            <div className="table-container">
              <table className="data-table">
                <thead>
                  <tr>
                    <th>Nome</th>
                    <th>Budget</th>
                    <th>Data Inizio</th>
                    <th>Data Fine</th>
                    <th>Reparto</th>
                    <th>Azioni</th>
                  </tr>
                </thead>
                <tbody>
                  {/** Mappa ogni progetto in una riga della tabella */}
                  {progetti.map((progetto) => (
                    <tr key={progetto.id}>
                      <td className="font-semibold">{progetto.nome}</td>
                      <td>€ {progetto.budget.toFixed(2)}</td>
                      <td>{progetto.dataInizio || "-"}</td>
                      <td>{progetto.dataFine || "-"}</td>
                      <td>
                        {progetto.repartoNome || progetto.repartoId
                          ? "Reparto #" + (progetto.repartoId || "N/A")
                          : "-"}
                      </td>
                      <td className="actions-cell">
                        {/** Pulsanti Modifica ed Elimina */}
                        <button
                          onClick={() => gestisciModifica(progetto)}
                          className="btn-icon btn-edit"
                          title="Modifica"
                        >
                          ✏️
                        </button>
                        <button
                          onClick={() => gestisciElimina(progetto.id)}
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

export default Progetti;
