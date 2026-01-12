import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { Pessoa } from '../../shared/models/pessoaModel';

import { Store } from '../../shared/utils/util.store';
import { BeneficioService } from '../../service/beneficio.service';
import { LoaderService } from '../../service/loader.service';
import { CartaoBeneficioResponse, BeneficioResponse } from '../../shared/models/cartaoBeneficioModel';
import { Beneficio } from '../../shared/models/beneficioModel';

@Component({
  selector: 'app-cartao-beneficio-component',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './cartao-beneficio-component.html',
  styleUrl: './cartao-beneficio-component.scss',
})
export class CartaoBeneficioComponent implements OnInit {
  tipoModal: 'info' | 'add' | null = null;

  //Variavel usada ao clicar no botão 'transferir'
  transferindoBeneficio: boolean = false;

  beneficiosParaTransferir: Beneficio[] = [];

  cartaoBeneficio!: CartaoBeneficioResponse;
  usuario?: Pessoa = {};
  beneficios: Beneficio[] = [];

  //Variavel usada para identificar se cliente possui ou nao beneficios
  possuiBeneficio: boolean = false;

  //Variavel para quando cliente clica em algum beneficio específico, seja para editar, excluir ou visualizar
  beneficioSelecionado: Beneficio = {
    id: '',
    nome: '',
    descricao: '',
    tipo: 'Mensal',
    valor: 0,
  };

  constructor(
    private store: Store,
    private beneficioService: BeneficioService,
    private loaderService: LoaderService
  ) {}

  ngOnInit(): void {
    this.cartaoBeneficio = { beneficios: [] };
    this.beneficioService.consultarBeneficio(this.store.value.clienteCadastro.cpf!).subscribe({
      next: (respose: BeneficioResponse) => {
        this.store.set('beneficioResponse', respose);
        //Variavel principal recebe valor da API que retorna informacoes do cliente
        this.cartaoBeneficio.beneficios = respose;
        
        //Valida se cliente tem ou nao beneficio registrado, para exibicao ou nao do disclaimer
        this.possuiBeneficio = respose.length > 0;
        
        //Popula a variavel usuario para exibir na ficha do beneficio
        this.usuario = this.store.value.clienteCadastro;
        this.loaderService.hide();
      },
    });
  }

  abrirModalEditar(modal: 'info' | 'add', beneficio: Beneficio) {
    this.beneficioSelecionado = beneficio;
    this.store.set('beneficioSelecionado', this.beneficioSelecionado);
    this.beneficiosParaTransferir = this.cartaoBeneficio.beneficios!.filter(
      (b) => b.id !== beneficio.id
    );
    this.tipoModal = modal;
  }

  abrirModalAdicionar(modal: 'info' | 'add') {
    this.tipoModal = modal;
  }

  fecharModal() {
    this.tipoModal = null;
    this.transferindoBeneficio = false;
  }

  transferirModal() {
    this.transferindoBeneficio = true;
  }

  transferirBeneficio(form: NgForm) {
    this.transferindoBeneficio = false;
    this.tipoModal = null;
    this.loaderService.show();
    this.beneficioService
      .atualizarBeneficio(
        this.beneficioSelecionado?.id!,
        form.value.toId,
        form.value.amount,
        this.usuario?.cpf!
      )
      .subscribe({
        next: (resp: BeneficioResponse) => {
          this.cartaoBeneficio.beneficios = resp;
          this.loaderService.hide();
        },
      });
  }

  excluirbeneficio() {
    this.tipoModal = null;
    this.loaderService.show();
    this.beneficioService.deletarBeneficio(this.beneficioSelecionado, this.usuario?.cpf!).subscribe({
      next: (resp: BeneficioResponse) => {
        this.possuiBeneficio = resp.length > 0;
        this.cartaoBeneficio.beneficios = resp;
        this.loaderService.hide();
      },
    });
  }

  adicionarBeneficio(form: NgForm) {
    this.loaderService.show();
    this.tipoModal = null;
    this.beneficioService.adicionarBeneficio(form.value, this.store.value.clienteCadastro.cpf!).subscribe({
      next: (resp: BeneficioResponse) => {
        this.possuiBeneficio = true;
        this.cartaoBeneficio.beneficios = resp;
        this.loaderService.hide();
      },
    });
  }
}
