package com.progetto.gestionale.repository;

/**
 * ============================================================================
 * FILE: ProgettoRepository.java
 * ============================================================================
 * Interfaccia Repository per l'accesso ai dati dei Progetti.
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
 * - findByBudgetGreaterThan(double budget)
 * - findByBudgetLessThan(double budget)
 * - findByNome(String nome)
 * 
 * @author Industriatech
 * @version 1.0
 */

import com.progetto.gestionale.entity.Progetto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * @Repository - Indica a Spring che questa interfaccia è un bean Repository
 */
@Repository

/**
 * Interfaccia ProgettoRepository
 * 
 * Estende JpaRepository<Progetto, Long>:
 * - Progetto: tipo di entità gestita dal repository
 * - Long: tipo della chiave primaria (ID)
 */
public interface ProgettoRepository extends JpaRepository<Progetto, Long> {

    /**
     * findByBudgetGreaterThan - Trova progetti con budget > valore
     * 
     * @param budget Valore minimo di budget
     * @return Lista di progetti con budget maggiore del valore
     * 
     * Spring Data JPA genera automaticamente la query SQL:
     * SELECT * FROM progetti WHERE budget > ?
     * 
     * "GreaterThan" è una keyword di Spring Data che significa ">".
     * 
     * Utilizzato per:
     * - Filtrare progetti per budget minimo
     * - Analisi finanziaria (progetti di grande portata)
     */
    List<Progetto> findByBudgetGreaterThan(double budget);

    /**
     * findByBudgetLessThan - Trova progetti con budget < valore
     * 
     * @param Budget Valore massimo di budget (notare la B maiuscola)
     * @return Lista di progetti con budget minore del valore
     * 
     * Spring Data JPA genera automaticamente la query SQL:
     * SELECT * FROM progetti WHERE budget < ?
     * 
     * "LessThan" è una keyword di Spring Data che significa "<".
     * 
     * Utilizzato per:
     * - Filtrare progetti per budget massimo
     * - Analisi finanziaria (progetti di piccola portata)
     */
    List<Progetto> findByBudgetLessThan(double Budget);

    /**
     * findByNome - Trova un progetto per nome
     * 
     * @param nome Nome del progetto da cercare
     * @return Optional contenente il progetto se trovato, vuoto altrimenti
     * 
     * Spring Data JPA genera automaticamente la query SQL:
     * SELECT * FROM progetti WHERE nome = ?
     * 
     * Restituisce Optional perché il nome potrebbe non esistere.
     * 
     * Utilizzato per:
     * - Verificare l'unicità del nome prima di creare un progetto
     * - Cercare rapidamente un progetto per nome
     */
    Optional<Progetto> findByNome(String nome);
}
