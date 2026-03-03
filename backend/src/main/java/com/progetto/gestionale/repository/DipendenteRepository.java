package com.progetto.gestionale.repository;

/**
 * ============================================================================
 * FILE: DipendenteRepository.java
 * ============================================================================
 * Interfaccia Repository per l'accesso ai dati dei Dipendenti.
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
 * - findByEmail(String email)
 * - findByRuolo(String ruolo)
 * - findByStipendioGreaterThan(double stipendio)
 * 
 * @author Industriatech
 * @version 1.0
 */

import com.progetto.gestionale.entity.Dipendente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * @Repository - Indica a Spring che questa interfaccia è un bean Repository
 * 
 * Questa annotation:
 * 1. Registra il repository come bean nel contesto Spring
 * 2. Abilita la traduzione delle eccezioni JDBC in Spring DataAccessException
 * 3. Permette a Spring di creare automaticamente l'implementazione
 * 
 * Spring Boot scannerà questa interfaccia e creerà un proxy
 * che implementa tutti i metodi dichiarati.
 */
@Repository

/**
 * Interfaccia DipendenteRepository
 * 
 * Estende JpaRepository<Dipendente, Long>:
 * - Dipendente: tipo di entità gestita dal repository
 * - Long: tipo della chiave primaria (ID)
 * 
 * JpaRepository fornisce automaticamente:
 * - CRUD completo (Create, Read, Update, Delete)
 * - Paginazione e ordinamento
 * - Gestione delle transazioni
 * 
 * Non serve implementare nulla: Spring crea l'implementazione
 * automaticamente durante l'avvio dell'applicazione.
 */
public interface DipendenteRepository extends JpaRepository<Dipendente, Long> {

    /**
     * findByEmail - Trova un dipendente per email
     * 
     * @param email Indirizzo email da cercare
     * @return Optional contenente il dipendente se trovato, vuoto altrimenti
     * 
     * Spring Data JPA genera automaticamente la query SQL:
     * SELECT * FROM dipendenti WHERE email = ?
     * 
     * Naming convention:
     * - "findBy" prefisso per le query di selezione
     * - "Email" nome del campo da cercare (case-sensitive)
     * 
     * Restituisce Optional perché l'email potrebbe non esistere.
     * 
     * Utilizzato per:
     * - Verificare l'unicità dell'email prima di creare un dipendente
     * - Cercare rapidamente un dipendente per email
     */
    Optional<Dipendente> findByEmail(String email);

    /**
     * findByRuolo - Trova tutti i dipendenti per ruolo
     * 
     * @param ruolo Ruolo da cercare (es. "Sviluppatore")
     * @return Lista di dipendenti con quel ruolo
     * 
     * Spring Data JPA genera automaticamente la query SQL:
     * SELECT * FROM dipendenti WHERE ruolo = ?
     * 
     * Restituisce una lista (può essere vuota se nessun dipendente
     * ha quel ruolo).
     * 
     * Utilizzato per filtrare dipendenti per categoria professionale.
     */
    List<Dipendente> findByRuolo(String ruolo);

    /**
     * findByStipendioGreaterThan - Trova dipendenti con stipendio > valore
     * 
     * @param stipendio Valore minimo di stipendio
     * @return Lista di dipendenti con stipendio maggiore del valore
     * 
     * Spring Data JPA genera automaticamente la query SQL:
     * SELECT * FROM dipendenti WHERE stipendio > ?
     * 
     * "GreaterThan" è una keyword di Spring Data che significa ">".
     * 
     * Utilizzato per analisi retributive o filtraggio avanzato.
     */
    List<Dipendente> findByStipendioGreaterThan(double stipendio);
}
