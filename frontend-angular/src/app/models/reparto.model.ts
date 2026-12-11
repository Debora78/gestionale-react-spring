// Interfaccia che rappresenta un singolo Reparto (allineata a RepartoDTO di Spring Boot)
export interface Reparto {
  id?: number;
  nome: string;
  descrizione?: string;
}

// Interfaccia generica che rispecchia la risposta standard ApiResponse<T> del backend
export interface ApiResponse<T> {
  status: number;
  message: string;
  data: T;
}
