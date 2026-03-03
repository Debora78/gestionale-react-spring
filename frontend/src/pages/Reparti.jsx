/**
 * ============================================================================
 * FILE: Reparti.jsx
 * ============================================================================
 * Pagina di gestione dei Reparti dell'applicazione Gestionale.
 * Permette di visualizzare, aggiungere, modificare ed eliminare reparti.
 * 
 * Funzioni principali:
 * - Visualizza lista reparti in formato card (grid layout)
 * - Form per aggiunta/modifica reparto
 * - Gestione stato di loading ed errori
 * - Validazione unicità nome reparto
 * - Gestione eliminazione con vincoli (dipendenti/progetti associati)
 * 
 * Particolarità:
 * - Layout a card invece che tabella
 * - Nome reparto deve essere unico (vincolo database)
 * - Eliminazione bloccata se reparto ha dipendenti/progetti associati
 * 
 * @author Industriatech
 * @version 1.0
 */

import { useEffect, useState, useCallback } from "react";
import { repartiService } from "../services/repartiService";
import { repartoFormSchema } from "../data/form";

/**
 * Componente Reparti
 * 
 * Gestisce l'intera CRUD dei reparti con:
 * - State per reparti, form, loading, error
 * - Effetti per caricamento iniziale dati
 * - Handler per form submit, modifica, elimina
 * - Gestione errori specifica per vincoli di integrità
 * 
 * @returns {JSX.Element} La pagina di gestione reparti
 */
const Reparti = () => {
  // ==========================================================================
  // STATE - Gestione dello stato del componente
  // ==========================================================================
  
  /** reparti: Array di tutti i reparti caricati dal backend */
  const [reparti, setReparti] = useState([]);
  
  /** formReparto: Stato corrente del form (basato su repartoFormSchema) */
  const [formReparto, setFormReparto] = useState(repartoFormSchema);
  
  /** modificaId: ID del reparto in modifica, null se modalità aggiunta */
  const [modificaId, setModificaId] = useState(null);
  
  /** loading: true durante il caricamento dati dal backend */
  const [loading, setLoading] = useState(true);
  
  /** error: Messaggio di errore da visualizzare all'utente */
  const [error, setError] = useState(null);

  // ==========================================================================
  // FUNZIONI DI CARICAMENTO DATI
  // ==========================================================================

  /**
   * caricaDati - Funzione per caricare tutti i reparti dal backend
   * 
   * Usata con useCallback per stabilizzare il riferimento e prevenire
   * re-render multipli del componente.
   * 
   * Gestione errori:
   * - ERR_NETWORK: backend non raggiungibile
   * - err.response: errore HTTP dal server
   */
  const caricaDati = useCallback(() => {
    setLoading(true);
    setError(null);

    repartiService
      .getReparti()
      .then((data) => {
        setReparti(data);
        setLoading(false);
      })
      .catch((err) => {
        console.error("Errore nel caricamento reparti:", err);
        if (err.code === 'ERR_NETWORK') {
          setError("Backend non raggiungibile. Assicurati che il server sia avviato su http://localhost:8081");
        } else if (err.response) {
          setError("Impossibile caricare i reparti: " + (err.response?.data?.message || "Errore di connessione"));
        }
        setLoading(false);
      });
  }, []);

  /**
   * useEffect - Carica i reparti al montaggio del componente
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
   * - Copia nome e valore dal target dell'evento
   * - Aggiorna lo stato del form con il nuovo valore
   */
  const gestisciField = (event) => {
    const { name, value } = event.target;
    setFormReparto((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  /**
   * gestisciSalvaReparto - Gestisce l'invio del form
   * 
   * @param {Event} event - Evento di submit del form
   * 
   * Logica:
   * - Se modificaId è presente: aggiorna reparto esistente (PUT)
   * - Se modificaId è null: crea nuovo reparto (POST)
   * - Gestione errore specifico per nome duplicato (400 Bad Request)
   */
  const gestisciSalvaReparto = (event) => {
    event.preventDefault();

    if (modificaId) {
      // Modalità modifica
      repartiService
        .aggiornaReparto(modificaId, formReparto)
        .then(() => {
          alert("Reparto aggiornato con successo!");
          setFormReparto(repartoFormSchema);
          setModificaId(null);
          caricaDati();
        })
        .catch((err) => {
          console.error("Errore nell'aggiornamento:", err);
          alert("Errore nell'aggiornamento del reparto");
        });
    } else {
      // Modalità aggiunta
      repartiService
        .creaReparto(formReparto)
        .then(() => {
          alert("Reparto aggiunto con successo!");
          setFormReparto(repartoFormSchema);
          caricaDati();
        })
        .catch((err) => {
          console.error("Errore nell'inserimento:", err);
          // Gestione errore specifico per nome duplicato
          if (err.response?.status === 400) {
            alert("Errore: Questo nome reparto esiste già!");
          } else {
            alert("Errore nell'inserimento del reparto");
          }
        });
    }
  };

  /**
   * gestisciModifica - Prepara il form per modificare un reparto
   * 
   * @param {Object} reparto - Oggetto reparto da modificare
   * 
   * Popola il form con i dati del reparto selezionato
   * e imposta modificaId per attivare la modalità modifica.
   */
  const gestisciModifica = (reparto) => {
    setFormReparto({
      nome: reparto.nome,
      descrizione: reparto.descrizione || "",
    });
    setModificaId(reparto.id);
    window.scrollTo({ top: 0, behavior: "smooth" });
  };

  /**
   * gestisciElimina - Elimina un reparto dopo conferma
   * 
   * @param {number} id - ID del reparto da eliminare
   * 
   * Mostra conferma con window.confirm prima di procedere.
   * 
   * Gestione errori:
   * - Se il reparto ha dipendenti/progetti associati, l'eliminazione fallisce
   * - Il backend restituisce 400 Bad Request con messaggio specifico
   */
  const gestisciElimina = (id) => {
    if (window.confirm("Sei sicuro di voler eliminare questo reparto?")) {
      repartiService
        .eliminaReparto(id)
        .then(() => {
          alert("Reparto eliminato con successo!");
          caricaDati();
        })
        .catch((err) => {
          console.error("Errore nell'eliminazione:", err);
          // Gestione errore specifico per vincoli di integrità
          if (err.response?.status === 400) {
            alert("Non è possibile eliminare questo reparto perché associato a dipendenti o progetti!");
          } else {
            alert("Errore nell'eliminazione del reparto");
          }
        });
    }
  };

  /**
   * annullaModifica - Annulla la modifica in corso
   * 
   * Resetta il form allo schema iniziale e rimuove modificaId.
   */
  const annullaModifica = () => {
    setFormReparto(repartoFormSchema);
    setModificaId(null);
  };

  // ==========================================================================
  // RENDER - Rendering del componente
  // ==========================================================================
  return (
    <div className="page-container">
      {/** Header della pagina con titolo e sottotitolo */}
      <div className="page-header">
        <h1>🏢 Gestione Reparti</h1>
        <p className="page-subtitle">Organizza i reparti della tua azienda</p>
      </div>

      {/** Visualizza messaggio di errore se presente */}
      {error && <div className="alert alert-error">{error}</div>}

      {/** Griglia con form a sinistra e lista a destra */}
      <div className="content-grid">
        {/** FORM CARD - Scheda per aggiunta/modifica reparto */}
        <div className="form-card">
          <h2>{modificaId ? "✏️ Modifica Reparto" : "➕ Aggiungi Nuovo Reparto"}</h2>
          <form onSubmit={gestisciSalvaReparto}>
            {/** Campo Nome Reparto - Input testo obbligatorio */}
            <div className="form-group">
              <label htmlFor="nome">Nome Reparto *</label>
              <input
                id="nome"
                type="text"
                name="nome"
                placeholder="Es. Amministrazione, Produzione..."
                className="form-input"
                onChange={gestisciField}
                value={formReparto.nome}
                required
              />
            </div>

            {/** Campo Descrizione - Textarea opzionale */}
            <div className="form-group">
              <label htmlFor="descrizione">Descrizione</label>
              <textarea
                id="descrizione"
                name="descrizione"
                placeholder="Descrivi le attività del reparto..."
                className="form-input textarea"
                rows="4"
                onChange={gestisciField}
                value={formReparto.descrizione}
              />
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

        {/** LIST CARD - Scheda con lista reparti (layout a card) */}
        <div className="list-card">
          <h2>📋 Lista Reparti</h2>
          
          {/** Stato di caricamento */}
          {loading ? (
            <div className="loading">
              <div className="loading-spinner"></div>
              <p>Caricamento reparti in corso...</p>
            </div>
          ) : error ? (
            {/** Stato di errore con pulsante retry */}
            <div className="alert alert-error">
              <p>⚠️ {error}</p>
              <button onClick={caricaDati} className="btn btn-primary" style={{marginTop: '10px'}}>
                🔄 Riprova
              </button>
            </div>
          ) : reparti.length === 0 ? (
            {/** Stato vuoto - nessun reparto */}
            <div className="empty-state">
              <p>Nessun reparto presente</p>
            </div>
          ) : (
            {/** Grid di card con lista reparti */}
            <div className="cards-grid">
              {reparti.map((reparto) => (
                <div key={reparto.id} className="card-item">
                  {/** Header della card con nome e pulsanti azione */}
                  <div className="card-header">
                    <h3 className="card-title">🏢 {reparto.nome}</h3>
                    <div className="card-actions">
                      <button
                        onClick={() => gestisciModifica(reparto)}
                        className="btn-icon btn-edit"
                        title="Modifica"
                      >
                        ✏️
                      </button>
                      <button
                        onClick={() => gestisciElimina(reparto.id)}
                        className="btn-icon btn-delete"
                        title="Elimina"
                      >
                        🗑️
                      </button>
                    </div>
                  </div>
                  
                  {/** Descrizione del reparto (solo se presente) */}
                  {reparto.descrizione && (
                    <p className="card-description">{reparto.descrizione}</p>
                  )}
                  
                  {/** Footer della card con ID del reparto */}
                  <div className="card-footer">
                    <small className="text-muted">
                      ID: #{reparto.id}
                    </small>
                  </div>
                </div>
              ))}
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

export default Reparti;
