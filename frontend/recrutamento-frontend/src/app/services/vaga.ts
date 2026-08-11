import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Vaga {
  id: number;
  titulo: string;
  descricao: string;
  requisitos: string;
  departamento: string;
  status: string;
  dataCriacao: string;
}

@Injectable({
  providedIn: 'root'
})
export class VagaService {

  private readonly apiUrl = 'http://localhost:8080/api/vagas';

  constructor(private http: HttpClient) {}

  listar(): Observable<Vaga[]> {
    return this.http.get<Vaga[]>(this.apiUrl);
  }

  candidatar(usuarioId: number, vagaId: number): Observable<any> {
    return this.http.post('http://localhost:8080/api/candidaturas', {
      usuarioId,
      vagaId
    });
  }
}
