import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { HttpClient } from '@angular/common/http';
import { Pessoa } from '../shared/models/pessoaModel';
import { PessoaResponse } from '../shared/models/cartaoBeneficioModel';

@Injectable({
  providedIn: 'root',
})
export class ClienteService {
  constructor(private http: HttpClient) {}

  cadastroCliente(pessoaModel: Pessoa): Observable<PessoaResponse> {
    let body = {
      cpf: pessoaModel.cpf,
      idade: pessoaModel.idade,
      sexo: pessoaModel.sexo,
      nome: pessoaModel.nome,
    };
    const url = 'http://localhost:4000/cliente/cadastrar';
    return this.http.post<PessoaResponse>(url, body);
  }

  loginCliente(cpf: string): Observable<PessoaResponse> {
    const url = 'http://localhost:4000/cliente/login';
    return this.http.post<PessoaResponse>(url, {}, { params: { cpf: cpf } });
  }
}
