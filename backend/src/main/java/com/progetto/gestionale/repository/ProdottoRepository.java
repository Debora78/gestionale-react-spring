package com.progetto.gestionale.repository;

/**
 * ============================================================================
 * FILE: ProdottoRepository.java
 * ============================================================================
 * Interfaccia Repository per l'accesso ai dati dei Prodotti.
 * Estende JpaRepository per ereditare metodi CRUD predefiniti.
 * 
 * Spring Data JPA crea automaticamente l'implementazione a runtime.
 * Non è necessario scrivere codice SQL: Spring genera le query
 * automaticamente basandosi sui nomi dei metodi.
 * 
 * Questo repository è semplice: non definisce metodi custom
 * perché il prodotto non ha relazioni complesse e le operazioni
 * sono solo CRUD di base.
 * 
 * @author Industriatech
 * @version 1.0
 */

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.progetto.gestionale.entity.Prodotto;

/**
 * @Repository - Indica a Spring che questa interfaccia è un bean Repository
 * 
 * Questa annotation:
 * 1. Registra il repository come bean nel contesto Spring
 * 2. Abilita la traduzione delle eccezioni JDBC in Spring DataAccessException
 * 3. Permette a Spring di creare automaticamente l'implementazione
 */
@Repository

/**
 * Interfaccia ProdottoRepository
 * 
 * Estende JpaRepository<Prodotto, Long>:
 * - Prodotto: tipo di entità gestita dal repository
 * - Long: tipo della chiave primaria (ID)
 * 
 * JpaRepository fornisce automaticamente:
 * - CRUD completo (Create, Read, Update, Delete)
 * - Paginazione e ordinamento
 * - Gestione delle transazioni
 * 
 * Metodi disponibili (ereditati):
 * - findAll(): List<Prodotto> - Recupera tutti i prodotti
 * - findById(Long id): Optional<Prodotto> - Recupera per ID
 * - save(Prodotto p): Prodotto - Salva/aggiorna prodotto
 * - deleteById(Long id): void - Elimina per ID
 * - existsById(Long id): boolean - Verifica esistenza
 * - count(): long - Conta i prodotti
 */
public interface ProdottoRepository extends JpaRepository<Prodotto, Long> {
    /**
     * Questo repository non definisce metodi custom.
     * 
     * Tutte le operazioni necessarie sono fornite da JpaRepository.
     * 
     * Se in futuro servisse una query personalizzata (es. findByTitolo),
     * basterebbe aggiungere il metodo:
     * 
     * List<Prodotto> findByTitoloContaining(String keyword);
     * 
     * Spring genererebbe automaticamente la query SQL corrispondente.
     */
}
