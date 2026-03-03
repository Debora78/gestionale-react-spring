package com.progetto.gestionale.util;

/**
 * ============================================================================
 * FILE: MapperUtils.java
 * ============================================================================
 * Classe di utilità per la conversione tra Entity e DTO.
 * Fornisce metodi statici per convertire oggetti Entity (usati per la
 * persistenza su database) in oggetti DTO (usati per il trasferimento dati)
 * e viceversa.
 * 
 * Pattern utilizzato: Mapper Pattern
 * - Separa la logica di conversione dalla logica di business
 * - Centralizza le regole di mappatura
 * - Facilita la manutenzione (cambi in un solo punto)
 * 
 * Entità gestite:
 * - Reparto <-> RepartoDTO
 * - Dipendente <-> DipendenteDTO
 * - Progetto <-> ProgettoDTO
 * - Prodotto <-> ProdottoDTO
 * 
 * @author Industriatech
 * @version 1.0
 */

import com.progetto.gestionale.entity.Progetto;
import com.progetto.gestionale.entity.Reparto;
import com.progetto.gestionale.entity.Dipendente;
import com.progetto.gestionale.entity.Prodotto;
import com.progetto.gestionale.dto.ProgettoDTO;
import com.progetto.gestionale.dto.DipendenteDTO;
import com.progetto.gestionale.dto.RepartoDTO;
import com.progetto.gestionale.dto.ProdottoDTO;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe di utilità statica per conversioni Entity <-> DTO.
 * 
 * Perché usare i DTO invece delle Entity direttamente?
 * 
 * 1. Disaccoppiamento: Il client non conosce la struttura del database
 * 2. Sicurezza: Non espongo dati sensibili delle entity
 * 3. Performance: Posso selezionare solo i campi necessari
 * 4. Flessibilità: Posso cambiare l'entity senza influenzare il client
 * 5. Serializzazione: Evito problemi di lazy loading con JSON
 * 
 * Questa classe NON contiene logica di business e NON accede al DB.
 * Si limita a copiare i dati da un oggetto all'altro.
 */
public class MapperUtils {
    
    /**
     * Costruttore privato per impedire l'istanziazione
     * 
     * Essendo una classe di utilità con metodi statici,
     * non ha senso creare istanze di questa classe.
     * 
     * Il costruttore privato previene:
     * - new MapperUtils() - istanziazione diretta
     * - Classi esterne che creano istanze
     * 
     * I metodi statici vengono chiamati direttamente:
     * MapperUtils.toRepartoDTO(reparto)
     */
    private MapperUtils(){}

    // ==========================================================================
    // REPARTO - Conversioni Reparto <-> RepartoDTO
    // ==========================================================================

    /**
     * toRepartoDTO - Converte un'entità Reparto in RepartoDTO
     * 
     * @param reparto Entità Reparto da convertire
     * @return RepartoDTO con gli stessi dati
     * 
     * Serve quando si restituiscono dati al client.
     * 
     * Logica di conversione:
     * 1. Controlla se l'entità è null (previene NullPointerException)
     * 2. Crea un nuovo DTO
     * 3. Copia i campi semplici: id, nome, descrizione
     * 4. Restituisce il DTO
     * 
     * Nota: Non include la lista dei dipendenti nel DTO per:
     * - Ridurre la quantità di dati scambiati
     * - Evitare loop infiniti (dipendente -> reparto -> dipendenti -> ...)
     */
    public static RepartoDTO toRepartoDTO(Reparto reparto){
        if(reparto == null){
            return null;
        }
        RepartoDTO dto = new RepartoDTO();
        // Copio i campi semplici
        dto.setId(reparto.getId());
        dto.setNome(reparto.getNome());
        dto.setDescrizione(reparto.getDescrizione());

        return dto;
    }

    /**
     * toRepartoEntity - Converte un DTO in un'entità Reparto
     * 
     * @param dto Oggetto RepartoDTO da convertire
     * @return Entità Reparto con gli stessi dati
     * 
     * Serve quando si ricevono dati dal client.
     * 
     * Logica di conversione:
     * 1. Controlla se il DTO è null
     * 2. Crea una nuova entity
     * 3. Copia i campi: nome, descrizione
     * 4. Restituisce l'entity
     * 
     * Nota: L'ID non viene copiato perché:
     * - Nella creazione: l'ID è generato dal database
     * - Nell'aggiornamento: l'ID è passato come parametro separato
     */
    public static Reparto toRepartoEntity(RepartoDTO dto){
        if(dto == null){
            return null;
        }
        Reparto reparto = new Reparto();

        reparto.setNome(dto.getNome());
        reparto.setDescrizione(dto.getDescrizione());

        return reparto;
    }

    // ==========================================================================
    // DIPENDENTE - Conversioni Dipendente <-> DipendenteDTO
    // ==========================================================================

    /**
     * toDipendenteDTO - Converte un'entità Dipendente in DipendenteDTO
     * 
     * @param dipendente Entità Dipendente da convertire
     * @return DipendenteDTO con gli stessi dati
     * 
     * Particolarità: Il reparto è rappresentato solo dall'ID,
     * non dall'oggetto completo. Questo riduce il coupling.
     * 
     * Logica di conversione:
     * 1. Controlla se l'entità è null
     * 2. Crea un nuovo DTO
     * 3. Copia i campi semplici
     * 4. Se il dipendente ha un reparto, copia solo l'ID del reparto
     * 5. Restituisce il DTO
     */
    public static DipendenteDTO toDipendenteDTO(Dipendente dipendente){
        if(dipendente == null){
            return null;
        }

        DipendenteDTO dto = new DipendenteDTO();

        dto.setId(dipendente.getId());
        dto.setNome(dipendente.getNome());
        dto.setCognome(dipendente.getCognome());
        dto.setEmail(dipendente.getEmail());
        dto.setStipendio(dipendente.getStipendio());
        dto.setDataAssunzione(dipendente.getDataAssunzione());

        // Se il dipendente ha un reparto, esponiamo solo l'ID
        // Non espongo l'oggetto completo per ridurre coupling
        if(dipendente.getReparto() != null){
            dto.setRepartoId(dipendente.getReparto().getId());
        }
        return dto;
    }

    /**
     * toDipendenteEntity - Converte un DTO in un'entità Dipendente
     * 
     * @param dto Oggetto DipendenteDTO da convertire
     * @return Entità Dipendente con gli stessi dati
     * 
     * Logica di conversione:
     * 1. Controlla se il DTO è null
     * 2. Crea una nuova entity
     * 3. Copia tutti i campi tranne il reparto
     * 4. Restituisce l'entity
     * 
     * Nota: Il reparto NON viene impostato qui perché:
     * - Richiederebbe un accesso al database (repartoRepository)
     * - Questa classe non deve accedere al DB
     * - La gestione delle relazioni è compito del Service
     */
    public static Dipendente toDipendenteEntity(DipendenteDTO dto){
        if(dto == null){
            return null;
        }
        Dipendente dipendente = new Dipendente();

        dipendente.setNome(dto.getNome());
        dipendente.setCognome(dto.getCognome());
        dipendente.setEmail(dto.getEmail());
        dipendente.setStipendio(dto.getStipendio());
        dipendente.setDataAssunzione(dto.getDataAssunzione());

        return dipendente;
    }

    // ==========================================================================
    // PROGETTO - Conversioni Progetto <-> ProgettoDTO
    // ==========================================================================

    /**
     * toProgettoDTO - Converte un'entità Progetto in ProgettoDTO
     * 
     * @param progetto Entità Progetto da convertire
     * @return ProgettoDTO con gli stessi dati
     * 
     * Particolarità: Le relazioni sono rappresentate solo da ID:
     * - repartoId: invece dell'oggetto Reparto completo
     * - dipendentiId: lista di ID invece della lista di oggetti Dipendente
     * 
     * Logica di conversione:
     * 1. Controlla se l'entità è null
     * 2. Crea un nuovo DTO
     * 3. Copia i campi semplici
     * 4. Se c'è un reparto, copia solo l'ID
     * 5. Se ci sono dipendenti, converte la lista di entity in lista di ID
     * 6. Restituisce il DTO
     */
    public static ProgettoDTO toProgettoDTO(Progetto progetto){
        if(progetto == null){
            return null;
        }
        ProgettoDTO dto = new ProgettoDTO();

        dto.setId(progetto.getId());
        dto.setNome(progetto.getNome());
        dto.setBudget(progetto.getBudget());
        dto.setDataInizio(progetto.getDataInizio());
        dto.setDataFine(progetto.getDataFine());

        // Se il progetto ha un reparto, esponiamo solo l'ID
        if(progetto.getReparto() != null){
            dto.setRepartoId(progetto.getReparto().getId());
        }
        
        /*
         * Se il progetto ha dipendenti associati, trasformo la
         * lista di entity Dipendente in lista di ID numerici.
         * 
         * Stream API:
         * - .stream(): crea uno stream dalla lista
         * - .map(Dipendente::getId): estrae l'ID da ogni dipendente
         * - .collect(Collectors.toList()): raccoglie gli ID in una lista
         */
        if(progetto.getDipendenti() != null){
            List<Long> dipendentiId = progetto.getDipendenti()
                    .stream()
                    .map(Dipendente::getId)
                    .collect(Collectors.toList());
            dto.setDipendentiId(dipendentiId);
        }
        return dto;
    }

    /**
     * toProgettoEntity - Converte un ProgettoDTO in entità Progetto
     * 
     * @param dto Oggetto ProgettoDTO da convertire
     * @return Entità Progetto con i campi base impostati
     * 
     * IMPORTANTE: Questa conversione è parziale.
     * 
     * Cosa viene copiato:
     * - nome, budget, dataInizio, dataFine
     * 
     * Cosa NON viene copiato:
     * - id: sarà gestito dal service
     * - reparto: richiede accesso al DB (repartoRepository)
     * - dipendenti: richiede accesso al DB (dipendenteRepository)
     * 
     * Le operazioni di recupero delle relazioni vanno fatte
     * nel Service perché richiedono accesso al Database.
     */
    public static Progetto toProgettoEntity(ProgettoDTO dto){
        if(dto == null){
            return null;
        }

        Progetto progetto = new Progetto();

        progetto.setNome(dto.getNome());
        progetto.setBudget(dto.getBudget());
        progetto.setDataInizio(dto.getDataInizio());
        progetto.setDataFine(dto.getDataFine());

        return progetto;
    }

    // ==========================================================================
    // PRODOTTO - Conversioni Prodotto <-> ProdottoDTO
    // ==========================================================================

    /**
     * toProdottoDTO - Converte un'entità Prodotto in ProdottoDTO
     * 
     * @param prodotto Entità Prodotto da convertire
     * @return ProdottoDTO con gli stessi dati
     * 
     * Il prodotto non ha relazioni con altre entità,
     * quindi la conversione è diretta (tutti i campi).
     * 
     * Logica di conversione:
     * 1. Controlla se l'entità è null
     * 2. Crea un nuovo DTO
     * 3. Copia tutti i campi inclusi i timestamp
     * 4. Restituisce il DTO
     */
    public static ProdottoDTO toProdottoDTO(Prodotto prodotto){
        if(prodotto == null){
            return null;
        }
        ProdottoDTO dto = new ProdottoDTO();

        dto.setId(prodotto.getId());
        dto.setTitolo(prodotto.getTitolo());
        dto.setDescrizione(prodotto.getDescrizione());
        dto.setUrlImmagine(prodotto.getUrlImmagine());
        dto.setPrezzo(prodotto.getPrezzo());
        dto.setDisponibile(prodotto.getDisponibile());
        dto.setQuantitaMagazzino(prodotto.getQuantitaMagazzino());
        dto.setDataCreazione(prodotto.getDataCreazione());
        dto.setDataUltimoAggiornamento(prodotto.getDataUltimoAggiornamento());

        return dto;
    }

    /**
     * toProdottoEntity - Converte un ProdottoDTO in entità Prodotto
     * 
     * @param dto Oggetto ProdottoDTO da convertire
     * @return Entità Prodotto con gli stessi dati
     * 
     * Logica di conversione:
     * 1. Controlla se il DTO è null
     * 2. Crea una nuova entity
     * 3. Copia tutti i campi tranne ID e timestamp
     * 4. Restituisce l'entity
     * 
     * Cosa NON viene copiato:
     * - id: sarà gestito dal service (o generato dal DB)
     * - dataCreazione: impostata automaticamente da @PrePersist
     * - dataUltimoAggiornamento: impostata automaticamente da @PreUpdate
     */
    public static Prodotto toProdottoEntity(ProdottoDTO dto){
        if(dto == null){
            return null;
        }

        Prodotto prodotto = new Prodotto();

        prodotto.setTitolo(dto.getTitolo());
        prodotto.setDescrizione(dto.getDescrizione());
        prodotto.setUrlImmagine(dto.getUrlImmagine());
        prodotto.setPrezzo(dto.getPrezzo());
        prodotto.setDisponibile(dto.getDisponibile());
        prodotto.setQuantitaMagazzino(dto.getQuantitaMagazzino());

        return prodotto;
    }
}
