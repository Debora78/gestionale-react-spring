package com.progetto.gestionale.config;

/**
 * ============================================================================
 * FILE: CorsConfig.java
 * ============================================================================
 * Classe di configurazione per abilitare CORS (Cross-Origin Resource Sharing).
 * Permette al frontend React di comunicare con il backend Spring Boot.
 * 
 * Problema risolto:
 * - I browser bloccano le richieste HTTP tra origini diverse (stessa policy)
 * - Frontend: http://localhost:5173
 * - Backend: http://localhost:8081
 * - Senza CORS, le chiamate API verrebbero bloccate dal browser
 * 
 * @author Industriatech
 * @version 1.0
 */

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * @Configuration - Indica a Spring che questa classe contiene bean
 * 
 * Questa classe non è un bean stesso, ma contiene metodi che creano bean.
 * Spring esegue automaticamente i metodi annotati con @Bean durante l'avvio.
 */
@Configuration
public class CorsConfig {

    /**
     * corsFilter - Bean che configura le regole CORS per l'applicazione
     * 
     * @return CorsFilter - Filtro che intercetta tutte le richieste e aggiunge
     *         gli header CORS necessari per permettere le chiamate cross-origin
     * 
     * Configurazione applicata:
     * - Origini consentite: localhost:5173 e localhost:5174 (Vite/React)
     * - Header consentiti: tutti (*)
     * - Metodi consentiti: tutti (GET, POST, PUT, DELETE, ecc.)
     * - Credenziali: consentite (per cookie/sessioni)
     * 
     * Il filtro si applica a "/*" cioè a tutti gli endpoint dell'applicazione.
     */
    @Bean
    public CorsFilter corsFilter() {
        /**
         * CorsConfiguration - Oggetto che contiene le regole CORS
         */
        CorsConfiguration config = new CorsConfiguration();
        
        /**
         * addAllowedOrigin - Autorizza specifiche origini (frontend)
         * 
         * Porta 5173: default di Vite per React
         * Porta 5174: eventuale seconda istanza in esecuzione
         * 
         * IMPORTANTE: In produzione, sostituire con il dominio reale:
         * config.addAllowedOrigin("https://www.iltuosito.it");
         */
        config.addAllowedOrigin("http://localhost:5173");
        config.addAllowedOrigin("http://localhost:5174");
        
        /**
         * addAllowedHeader("*") - Consente tutti gli header HTTP
         * 
         * Include: Content-Type, Authorization, ecc.
         * Utile per inviare JSON, token JWT, ecc.
         */
        config.addAllowedHeader("*");
        
        /**
         * addAllowedMethod("*") - Consente tutti i metodi HTTP
         * 
         * Include: GET, POST, PUT, DELETE, PATCH, OPTIONS
         * Necessario per operazioni CRUD complete
         */
        config.addAllowedMethod("*");
        
        /**
         * setAllowCredentials(true) - Permette invio di credenziali
         * 
         * Se true, il browser può inviare:
         * - Cookie
         * - Header di autenticazione
         * 
         * IMPORTANTE: Se usato, non si può usare "*" per le origini,
         * bisogna specificarle esplicitamente (come fatto sopra).
         */
        config.setAllowCredentials(true);

        /**
         * UrlBasedCorsConfigurationSource - Applica la configurazione agli URL
         * 
         * Mappa le regole CORS a specifici path dell'applicazione.
         */
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        
        /**
         * registerCorsConfiguration - Registra la configurazione
         * 
         * "/**" - Applica a tutti gli endpoint dell'applicazione
         * - /api/dipendenti
         * - /api/prodotti
         * - /api/progetti
         * - /api/reparti
         */
        source.registerCorsConfiguration("/**", config);

        /**
         * CorsFilter - Filtro che applica le regole CORS
         * 
         * Spring Boot esegue questo filtro prima di ogni richiesta HTTP,
         * aggiungendo gli header CORS necessari alla risposta.
         */
        return new CorsFilter(source);
    }
}
