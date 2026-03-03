package com.progetto.gestionale;

/**
 * ============================================================================
 * FILE: GestionaleApplication.java
 * ============================================================================
 * Classe principale dell'applicazione Spring Boot.
 * Punto di ingresso (entry point) dell'applicazione backend.
 * 
 * Funzioni principali:
 * - Avvia il server Spring Boot
 * - Configura automaticamente tutti i bean (@SpringBootApplication)
 * - Inizializza il contesto dell'applicazione
 * 
 * @author Industriatech
 * @version 1.0
 */

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @SpringBootApplication - Annotation composita che include:
 * 
 * 1. @Configuration: definisce la classe come fonte di bean definitions
 * 2. @EnableAutoConfiguration: abilita la configurazione automatica
 *    (Spring Boot configura automaticamente le dipendenze rilevate)
 * 3. @ComponentScan: scansiona il package corrente per trovare
 *    @Component, @Service, @Repository, @Controller
 * 
 * Questa annotation dice a Spring Boot:
 * - "Questa è la classe principale, parti da qui!"
 * - "Cerca tutti i bean nei package sottostanti"
 * - "Configura automaticamente JPA, Web, ecc."
 */
@SpringBootApplication
public class GestionaleApplication {

	/**
	 * main - Metodo principale di avvio dell'applicazione
	 * 
	 * @param args Array di argomenti da riga di comando (opzionali)
	 * 
	 * Questo metodo:
	 * - Viene chiamato quando si esegue "java -jar gestionale.jar"
	 * - Avvia Spring Boot che:
	 *   1. Crea il contesto dell'applicazione
	 *   2. Configura tutti i bean (@Service, @Repository, @Controller)
	 *   3. Avvia il server Tomcat embedded sulla porta 8081
	 *   4. Registra i mapping delle API REST
	 * 
	 * SpringApplication.run() restituisce il contesto dell'applicazione,
	 * che rimane attivo finché il server è in esecuzione.
	 */
	public static void main(String[] args) {
		SpringApplication.run(GestionaleApplication.class, args);
	}

}
