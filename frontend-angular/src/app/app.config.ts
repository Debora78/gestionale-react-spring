// Importa ApplicationConfig per definire la configurazione globale dell'applicazione Angular
import { ApplicationConfig, provideBrowserGlobalErrorListeners } from '@angular/core';
// Importa provideRouter per registrare le rotte dell'applicazione
import { provideRouter } from '@angular/router';
// Importa provideHttpClient per rendere disponibile HttpClient tramite Dependency Injection
import { provideHttpClient } from '@angular/common/http';

// Importa l'array delle rotte definito in app.routes.ts
import { routes } from './app.routes';

// Esporta la configurazione principale passata a bootstrapApplication in main.ts
export const appConfig: ApplicationConfig = {
  // Registra i provider globali necessari all'app
  providers: [
    // Gestisce gli errori globali del browser in Angular
    provideBrowserGlobalErrorListeners(),
    // Attiva il sistema di routing con le rotte definite
    provideRouter(routes),
    // Abilita le chiamate HTTP verso il backend Spring Boot (es. http://localhost:8081)[cite: 1]
    provideHttpClient(),
  ],
};