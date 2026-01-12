import { Injectable } from "@angular/core";
import { BehaviorSubject } from "rxjs";
import { Pessoa } from "../models/pessoaModel";
import { CartaoBeneficioResponse } from "../models/cartaoBeneficioModel";
import { Beneficio } from "../models/beneficioModel";


export interface State {
    beneficioSelecionado: Beneficio,
    erroAplicacao: boolean,
    clienteCadastro: Pessoa,
    beneficioResponse: CartaoBeneficioResponse

}
const dadosCliente: State = {
    beneficioSelecionado: new Beneficio(),
    erroAplicacao: false,
    clienteCadastro: new Pessoa(),
    beneficioResponse: new CartaoBeneficioResponse()
}

@Injectable({
    providedIn: 'root',
})
export class Store {
    private subject = new BehaviorSubject<State>(dadosCliente);

    get value() {
        return this.subject.value;
    }

    set(name: string, state: any) {
        this.subject.next({
            ...this.value,
            [name]: state,
        })
    }

}