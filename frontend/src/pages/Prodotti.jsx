/**
 * ============================================================================
 * FILE: Prodotti.jsx
 * ============================================================================
 * Pagina di gestione dei Prodotti dell'applicazione Gestionale.
 * Permette di visualizzare, aggiungere, modificare ed eliminare prodotti.
 * 
 * Funzioni principali:
 * - Visualizza lista prodotti in tabella
 * - Form per aggiunta/modifica prodotto
 * - Gestione stato di loading ed errori
 * - Upload immagine prodotto (tramite URL)
 * - Toggle disponibilità prodotto
 * 
 * @author Industriatech
 * @version 1.0
 */

import { useEffect, useState, useCallback } from "react";
import { prodottiService } from "../services/prodottiService";
import { prodottoFormSchema } from "../data/form";

/**
 * Componente Prodotti
 * 
 * Gestisce l'intera CRUD dei prodotti con:
 * - State per prodotti, form, loading, error
 * - Effetti per caricamento iniziale dati
 * - Handler per form submit, modifica, elimina
 * 
 * @returns {JSX.Element} La pagina di gestione prodotti
 */
const Prodotti = () => {
  // ==========================================================================
  // STATE - Gestione dello stato del componente
  // ==========================================================================
  
  /** prodotti: Array di tutti i prodotti caricati dal backend */
  const [prodotti, setProdotti] = useState([]);
  
  /** formProdotto: Stato corrente del form (basato su prodottoFormSchema) */
  const [formProdotto, setFormProdotto] = useState(prodottoFormSchema);
  
  /** modificaId: ID del prodotto in modifica, null se modalità aggiunta */
  const [modificaId, setModificaId] = useState(null);
  
  /** loading: true durante il caricamento dati dal backend */
  const [loading, setLoading] = useState(true);
  
  /** error: Messaggio di errore da visualizzare all'utente */
  const [error, setError] = useState(null);

  // ==========================================================================
  // FUNZIONI DI CARICAMENTO DATI
  // ==========================================================================

  /**
   * caricaDati - Funzione per caricare tutti i prodotti dal backend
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

    prodottiService
      .getProdotti()
      .then((data) => {
        setProdotti(data);
        setLoading(false);
      })
      .catch((err) => {
        console.error("Errore nel caricamento prodotti:", err);
        // Mostro l'errore solo se è diverso da errore di rete iniziale
        if (err.code !== 'ERR_NETWORK' && err.response) {
          setError("Impossibile caricare i prodotti: " + (err.response?.data?.message || "Errore di connessione"));
        } else if (err.code === 'ERR_NETWORK') {
          setError("Backend non raggiungibile. Assicurati che il server sia avviato su http://localhost:8081");
        }
        setLoading(false);
      });
  }, []);

  /**
   * useEffect - Carica i prodotti al montaggio del componente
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
    setFormProdotto((prev) => ({
      ...prev,
      [name]: type === "checkbox" ? checked : value,
    }));
  };

  /**
   * gestisciSalvaProdotto - Gestisce l'invio del form
   * 
   * @param {Event} event - Evento di submit del form
   * 
   * Logica:
   * - Se modificaId è presente: aggiorna prodotto esistente (PUT)
   * - Se modificaId è null: crea nuovo prodotto (POST)
   * - Converte prezzo e quantità nei tipi numerici corretti
   */
  const gestisciSalvaProdotto = (event) => {
    event.preventDefault();

    const datiProdotto = {
      ...formProdotto,
      prezzo: parseFloat(formProdotto.prezzo),
      quantitaMagazzino: parseInt(formProdotto.quantitaMagazzino, 10),
    };

    if (modificaId) {
      // Modalità modifica
      prodottiService
        .aggiornaProdotto(modificaId, datiProdotto)
        .then(() => {
          alert("Prodotto aggiornato con successo!");
          setFormProdotto(prodottoFormSchema);
          setModificaId(null);
          caricaDati();
        })
        .catch((err) => {
          console.error("Errore nell'aggiornamento:", err);
          alert("Errore nell'aggiornamento del prodotto");
        });
    } else {
      // Modalità aggiunta
      prodottiService
        .creaProdotto(datiProdotto)
        .then(() => {
          alert("Prodotto aggiunto con successo!");
          setFormProdotto(prodottoFormSchema);
          caricaDati();
        })
        .catch((err) => {
          console.error("Errore nell'inserimento:", err);
          alert("Errore nell'inserimento del prodotto");
        });
    }
  };

  /**
   * gestisciModifica - Prepara il form per modificare un prodotto
   * 
   * @param {Object} prodotto - Oggetto prodotto da modificare
   * 
   * Popola il form con i dati del prodotto selezionato
   * e imposta modificaId per attivare la modalità modifica.
   */
  const gestisciModifica = (prodotto) => {
    setFormProdotto({
      titolo: prodotto.titolo,
      descrizione: prodotto.descrizione || "",
      prezzo: prodotto.prezzo,
      quantitaMagazzino: prodotto.quantitaMagazzino || 0,
      urlImmagine: prodotto.urlImmagine || "",
      disponibile: prodotto.disponibile || true,
    });
    setModificaId(prodotto.id);
    window.scrollTo({ top: 0, behavior: "smooth" });
  };

  /**
   * gestisciElimina - Elimina un prodotto dopo conferma
   * 
   * @param {number} id - ID del prodotto da eliminare
   * 
   * Mostra conferma con window.confirm prima di procedere.
   */
  const gestisciElimina = (id) => {
    if (window.confirm("Sei sicuro di voler eliminare questo prodotto?")) {
      prodottiService
        .eliminaProdotto(id)
        .then(() => {
          alert("Prodotto eliminato con successo!");
          caricaDati();
        })
        .catch((err) => {
          console.error("Errore nell'eliminazione:", err);
          alert("Errore nell'eliminazione del prodotto");
        });
    }
  };

  /**
   * annullaModifica - Annulla la modifica in corso
   * 
   * Resetta il form allo schema iniziale e rimuove modificaId.
   */
  const annullaModifica = () => {
    setFormProdotto(prodottoFormSchema);
    setModificaId(null);
  };

  // ==========================================================================
  // RENDER - Rendering del componente
  // ==========================================================================
  return (
    <div className="page-container">
      {/** Header della pagina con titolo e sottotitolo */}
      <div className="page-header">
        <h1>📦 Gestione Prodotti</h1>
        <p className="page-subtitle">Gestisci il catalogo prodotti della tua azienda</p>
      </div>

      {/** Visualizza messaggio di errore se presente */}
      {error && <div className="alert alert-error">{error}</div>}

      {/** Griglia con form a sinistra e lista a destra */}
      <div className="content-grid">
        {/** FORM CARD - Scheda per aggiunta/modifica prodotto */}
        <div className="form-card">
          <h2>{modificaId ? "✏️ Modifica Prodotto" : "➕ Aggiungi Nuovo Prodotto"}</h2>
          <form onSubmit={gestisciSalvaProdotto}>
            {/** Campo Titolo - Input testo obbligatorio */}
            <div className="form-group">
              <label htmlFor="titolo">Titolo Prodotto *</label>
              <input
                id="titolo"
                type="text"
                name="titolo"
                placeholder="Inserisci il titolo del prodotto"
                className="form-input"
                onChange={gestisciField}
                value={formProdotto.titolo}
                required
              />
            </div>

            {/** Campo Descrizione - Textarea opzionale */}
            <div className="form-group">
              <label htmlFor="descrizione">Descrizione</label>
              <textarea
                id="descrizione"
                name="descrizione"
                placeholder="Descrivi il prodotto..."
                className="form-input textarea"
                rows="4"
                onChange={gestisciField}
                value={formProdotto.descrizione}
              />
            </div>

            {/** Riga con Prezzo e Quantità Magazzino */}
            <div className="form-row">
              <div className="form-group">
                <label htmlFor="prezzo">Prezzo (€) *</label>
                <input
                  id="prezzo"
                  type="number"
                  name="prezzo"
                  min={0}
                  step={0.01}
                  placeholder="0.00"
                  className="form-input"
                  onChange={gestisciField}
                  value={formProdotto.prezzo}
                  required
                />
              </div>

              <div className="form-group">
                <label htmlFor="quantitaMagazzino">Quantità in Magazzino *</label>
                <input
                  id="quantitaMagazzino"
                  type="number"
                  name="quantitaMagazzino"
                  min={0}
                  placeholder="0"
                  className="form-input"
                  onChange={gestisciField}
                  value={formProdotto.quantitaMagazzino}
                  required
                />
              </div>
            </div>

            {/** Campo URL Immagine - Input URL opzionale */}
            <div className="form-group">
              <label htmlFor="urlImmagine">URL Immagine</label>
              <input
                id="urlImmagine"
                type="url"
                name="urlImmagine"
                placeholder="https://example.com/immagine.jpg"
                className="form-input"
                onChange={gestisciField}
                value={formProdotto.urlImmagine}
              />
            </div>

            {/** Checkbox Disponibilità - Booleano */}
            <div className="form-group checkbox-group">
              <label className="checkbox-label">
                <input
                  type="checkbox"
                  name="disponibile"
                  checked={formProdotto.disponibile}
                  onChange={gestisciField}
                />
                <span>Prodotto disponibile</span>
              </label>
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

        {/** LIST CARD - Scheda con lista prodotti */}
        <div className="list-card">
          <h2>📋 Lista Prodotti</h2>
          
          {/** Stato di caricamento */}
          {loading ? (
            <div className="loading">
              <div className="loading-spinner"></div>
              <p>Caricamento prodotti in corso...</p>
            </div>
          ) : error ? (
            {/** Stato di errore con pulsante retry */}
            <div className="alert alert-error">
              <p>⚠️ {error}</p>
              <button onClick={caricaDati} className="btn btn-primary" style={{marginTop: '10px'}}>
                🔄 Riprova
              </button>
            </div>
          ) : prodotti.length === 0 ? (
            {/** Stato vuoto - nessun prodotto */}
            <div className="empty-state">
              <p>Nessun prodotto presente</p>
            </div>
          ) : (
            {/** Tabella dati con lista prodotti */}
            <div className="table-container">
              <table className="data-table">
                <thead>
                  <tr>
                    <th>Immagine</th>
                    <th>Titolo</th>
                    <th>Descrizione</th>
                    <th>Prezzo</th>
                    <th>Magazzino</th>
                    <th>Stato</th>
                    <th>Azioni</th>
                  </tr>
                </thead>
                <tbody>
                  {/** Mappa ogni prodotto in una riga della tabella */}
                  {prodotti.map((prodotto) => (
                    <tr key={prodotto.id}>
                      <td className="product-image-cell">
                        {prodotto.urlImmagine ? (
                          <img
                            src={prodotto.urlImmagine}
                            alt={prodotto.titolo}
                            className="product-thumbnail"
                            onError={(e) => {
                              e.target.src = "https://via.placeholder.com/50x50?text=No+Img";
                            }}
                          />
                        ) : (
                          <div className="product-placeholder">No Img</div>
                        )}
                      </td>
                      <td className="font-semibold">{prodotto.titolo}</td>
                      <td className="description-cell">
                        {prodotto.descrizione || "-"}
                      </td>
                      <td className="font-semibold">€ {prodotto.prezzo.toFixed(2)}</td>
                      <td>{prodotto.quantitaMagazzino}</td>
                      <td>
                        {/** Badge stato disponibilità */}
                        <span
                          className={`status-badge ${
                            prodotto.disponibile ? "status-success" : "status-danger"
                          }`}
                        >
                          {prodotto.disponibile ? "✓ Disponibile" : "✗ Non disp."}
                        </span>
                      </td>
                      <td className="actions-cell">
                        {/** Pulsanti Modifica ed Elimina */}
                        <button
                          onClick={() => gestisciModifica(prodotto)}
                          className="btn-icon btn-edit"
                          title="Modifica"
                        >
                          ✏️
                        </button>
                        <button
                          onClick={() => gestisciElimina(prodotto.id)}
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

export default Prodotti;
