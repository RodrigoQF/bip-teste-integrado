import { BeneficioResponse } from "../shared/models/cartaoBeneficioModel";

export const MOCK_CARTAO_ATUALIZAR: BeneficioResponse = 
   [
    {
      id: 'b1',
      nome: 'Benefício A',
      descricao: 'Benefício mensal',
      tipo: 'Mensal',
      valor: 100,
    },
    {
      id: 'b2',
      nome: 'Benefício B',
      descricao: 'Benefício reformulado',
      tipo: 'Eventual',
      valor: 200,
    },
  ]
;
