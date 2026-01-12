import { Beneficio } from "./beneficioModel";
import { Pessoa } from "./pessoaModel";

export class CartaoBeneficioResponse {
  beneficios?: Beneficio[];
}

export class PessoaResponse {
  pessoa?: Pessoa;
}

export type BeneficioResponse = Beneficio[];