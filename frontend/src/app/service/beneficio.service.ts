import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { HttpClient } from '@angular/common/http';
import { BeneficioResponse } from '../shared/models/cartaoBeneficioModel';
import { Beneficio } from '../shared/models/beneficioModel';

@Injectable({
  providedIn: 'root',
})
export class BeneficioService {
  constructor(private http: HttpClient) {}
  consultarBeneficio(cpf: string): Observable<BeneficioResponse> {
    const url = `http://localhost:4000/beneficio/consultar?cpf=${cpf}`;
    return this.http.get<BeneficioResponse>(url);
  }
  adicionarBeneficio(beneficio: Beneficio, cpf: string): Observable<BeneficioResponse> {
    let body = {
        nome: beneficio.nome,
        descricao: beneficio.descricao,
        valor: beneficio.valor,
    };
    const url = `http://localhost:4000/beneficio/adicionar?cpf=${cpf}`;
    return this.http.post<BeneficioResponse>(url, body);
  }
  atualizarBeneficio(fromId: string, toId: string, amount: number, cpf: string): Observable<BeneficioResponse> {
    const url = `http://localhost:4000/beneficio/atualizar?cpf=${cpf}&fromId=${fromId}&toId=${toId}&amount=${amount}`;
    return this.http.post<BeneficioResponse>(url, {});
  }

  deletarBeneficio(beneficio: Beneficio, cpf: string): Observable<BeneficioResponse> {
    const url = `http://localhost:4000/beneficio/deletar?cpf=${cpf}&id=${beneficio.id}`;
    return this.http.post<BeneficioResponse>(url, {});
  }
}
