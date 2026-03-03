package com.progetto.gestionale.repository;

/**
 * ============================================================================
 * FILE: RepartoRepository.java
 * ============================================================================
 * Interfaccia Repository per l'accesso ai dati dei Reparti.
 * Estende JpaRepository per ereditare metodi CRUD predefiniti.
 * 
 * Spring Data JPA crea automaticamente l'implementazione a runtime.
 * Non è necessario scrivere codice SQL: Spring genera le query
 * automaticamente basandosi sui nomi dei metodi.
 * 
 * Metodi ereditati da JpaRepository:
 * - findAll(), findById(), save(), deleteById(), existsById(), ecc.
 * 
 * Metodi custom definiti:
 * - findByNome(String nome)
 * - existsByNome(String nome)
 * 
 * @author Industriatech
 * @version 1.0
 */

import com.progetto.gestionale.entity.Reparto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * @Repository - Indica a Spring che questa interfaccia è un bean Repository
 */
@Repository

/**
 * Interfaccia RepartoRepository
 * 
 * Estende JpaRepository<Reparto, Long>:
 * - Reparto: tipo di entità gestita dal repository
 * - Long: tipo della chiave primaria (ID)
 * 
 * L'interfaccia si occupa dell'accesso ai dati della tabella "reparti".
 * Tutte le operazioni di lettura/scrittura passano attraverso questo repository.
 */
public interface RepartoRepository extends JpaRepository<Reparto, Long> {

    /**
     * findByNome - Trova un reparto per nome
     * 
     * @param nome Nome del reparto da cercare
     * @return Optional contenente il reparto se trovato, vuoto altrimenti
     * 
     * Spring Data JPA genera automaticamente la query SQL:
     * SELECT * FROM reparti WHERE nome = ?
     * 
     * Restituisce Optional perché il nome potrebbe non esistere.
     * 
     * Utilizzato per:
     * - Verificare l'esistenza di un reparto
     * - Ricerca rapida per nome
     * - Validazione prima della creazione (unicità)
     */
    Optional<Reparto> findByNome(String nome);

    /**
     * existsByNome - Verifica se esiste un reparto con un dato nome
     * 
     * @param nome Nome del reparto da verificare
     * @return true se il reparto esiste, false altrimenti
     * 
     * Spring Data JPA genera automaticamente la query SQL:
     * SELECT EXISTS(SELECT 1 FROM reparti WHERE nome = ?)
     * 
     * "exists" è una keyword di Spring Data che restituisce un booleano.
     * 
     * Differenza rispetto a findByNome:
     * - existsByNome: restituisce true/false (più efficiente)
     * - findByNome: restituisce l'oggetto Optional (se serve l'entità)
     * 
     * Utilizzato per:
     * - Verificare rapidamente l'unicità del nome
     * - Validazione form prima del salvataggio
     */
    boolean existsByNome(String nome);
}
