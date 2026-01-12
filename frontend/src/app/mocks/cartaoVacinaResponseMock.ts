import { BeneficioResponse } from "../shared/models/cartaoBeneficioModel";

export const MOCK_CARTAO: BeneficioResponse = 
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
      descricao: 'Benefício eventual',
      tipo: 'Eventual',
      valor: 250,
    },
  ]
