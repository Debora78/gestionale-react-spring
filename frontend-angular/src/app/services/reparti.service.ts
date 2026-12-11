// Importa Injectable e inject per la Dependency Injection moderna di Angular
import { Injectable, inject } from '@angular/core';
// Importa HttpClient per eseguire le chiamate REST verso Spring Boot
import { HttpClient } from '@angular/common/http';
// Importa Observable per gestire i flussi asincroni delle richieste HTTP
import { Observable } from 'rxjs';
// Importa le interfacce Reparto e ApiResponse definite nel model
import { Reparto, ApiResponse } from '../models/reparto.model';

@Injectable({
  // Rende il servizio disponibile a livello globale in tutta l'applicazione
  providedIn: 'root',
})
export class RepartiService {
  // Inietta l'istanza di HttpClient configurata in app.config.ts
  private http = inject(HttpClient);
  // URL base dell'endpoint Reparti esposto dal backend Spring Boot
  private apiUrl = 'http://localhost:8081/api/reparti';

  // Recupera l'elenco completo dei reparti (GET /api/reparti)
  getAll(): Observable<ApiResponse<Reparto[]>> {
    return this.http.get<ApiResponse<Reparto[]>>(this.apiUrl);
  }

  // Crea un nuovo reparto inviando i dati nel body (POST /api/reparti)
  create(reparto: Reparto): Observable<ApiResponse<Reparto>> {
    return this.http.post<ApiResponse<Reparto>>(this.apiUrl, reparto);
  }

  // Aggiorna un reparto esistente identificato da id (PUT /api/reparti/{id})
  update(id: number, reparto: Reparto): Observable<ApiResponse<Reparto>> {
    return this.http.put<ApiResponse<Reparto>>(`${this.apiUrl}/${id}`, reparto);
  }

  // Elimina un reparto tramite il suo id (DELETE /api/reparti/{id})
  delete(id: number): Observable<ApiResponse<void>> {
    return this.http.delete<ApiResponse<void>>(`${this.apiUrl}/${id}`);
  }
}
