import { ComponentFixture, TestBed } from '@angular/core/testing';
import { CartaoBeneficioComponent } from './cartao-beneficio-component';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { MOCK_CARTAO } from '../../mocks/cartaoVacinaResponseMock';
import { Router } from '@angular/router';
import { Store } from '../../shared/utils/util.store';
import { BeneficioService } from '../../service/beneficio.service';
import { MOCK_CARTAO_LOGIN } from '../../mocks/loginResponse';
import { NgForm } from '@angular/forms';
import { of } from 'rxjs';
import { MOCK_CARTAO_ATUALIZAR } from '../../mocks/mockAtualizarVacina';
import { MOCK_CARTAO_ADICIONAR } from '../../mocks/mockAdicionarVacina';
import { LoaderService } from '../../service/loader.service';

describe('CartaoBeneficioComponent', () => {
  let component: CartaoBeneficioComponent;
  let fixture: ComponentFixture<CartaoBeneficioComponent>;
  let storeMock: any;
  let beneficioService: any;
  let loaderService: any;
  let routerMock: any;

  beforeEach(async () => {
    let beneficioResponse = MOCK_CARTAO;
    storeMock = {
      set: jest.fn(),
      value: {
        clienteCadastro: {
          cpf: '12345678900',
          nome: 'Test User',
        },
        beneficioResponse: beneficioResponse,
      },
    };

    beneficioService = {
      consultarBeneficio: jest.fn().mockReturnValue(of(MOCK_CARTAO)),
      adicionarBeneficio: jest.fn(),
      atualizarBeneficio: jest.fn(),
      deletarBeneficio: jest.fn(),
    };

    loaderService = {
      show: jest.fn(),
      hide: jest.fn(),
    };

    routerMock = {
      navigate: jest.fn(),
    };

    await TestBed.configureTestingModule({
      imports: [CartaoBeneficioComponent, HttpClientTestingModule],
      providers: [
        {
          provide: Router,
          useValue: routerMock,
        },
        {
          provide: Store,
          useValue: storeMock,
        },
        {
          provide: BeneficioService,
          useValue: beneficioService,
        },
        {
          provide: LoaderService,
          useValue: loaderService,
        },
      ],
    }).compileComponents();

    fixture = TestBed.createComponent(CartaoBeneficioComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('Deve validar variavel possuiBeneficio para ser true quando cliente possuir beneficio cadastrado', () => {
    beneficioService.consultarBeneficio.mockReturnValue(of(MOCK_CARTAO));
    component.ngOnInit();
    expect(component.possuiBeneficio).toBeTruthy();
  });

  it('Deve validar variavel possuiBeneficio para ser false quando cliente não possuir beneficio cadastrado', () => {
    beneficioService.consultarBeneficio.mockReturnValue(of([]));
    component.ngOnInit();
    expect(component.possuiBeneficio).toBeFalsy();
  });

  it('Deve validar modal adicionar ', () => {
    component.abrirModalAdicionar('add');
    expect(component.tipoModal).toBe('add');
  });

  it('Deve fechar modal ', () => {
    component.fecharModal();
    expect(component.tipoModal).toBe(null);
  });

  it('Deve alterar flag para true quando clicar em transferir ', () => {
    component.transferirModal();
    expect(component.transferindoBeneficio).toBe(true);
  });

  it('Deve abrir modal editar ', () => {
    component.abrirModalEditar('info', MOCK_CARTAO[0]);
    expect(component.beneficioSelecionado).toEqual(MOCK_CARTAO[0]);
    expect(storeMock.set).toHaveBeenCalledWith('beneficioSelecionado', MOCK_CARTAO[0]);
    expect(component.tipoModal).toBe('info');
  });

  it('Deve transferir beneficio ', () => {
    component.beneficioSelecionado = MOCK_CARTAO[0];
    component.usuario = { cpf: '12345678900' };
    const formMock = {
      valid: true,
      value: {
        toId: 'b2',
        amount: 50,
      },
    } as unknown as NgForm;

    beneficioService.atualizarBeneficio.mockReturnValue(of(MOCK_CARTAO));
    component.transferirBeneficio(formMock);
    expect(beneficioService.atualizarBeneficio).toHaveBeenCalledWith('b1', 'b2', 50, '12345678900');
    expect(component.cartaoBeneficio.beneficios).toEqual(MOCK_CARTAO);
  });

  it('Deve excluir beneficio ', () => {
    component.beneficioSelecionado = MOCK_CARTAO[0];
    component.usuario = { cpf: '12345678900' };
    beneficioService.deletarBeneficio.mockReturnValue(of([MOCK_CARTAO[1]]));
    component.excluirbeneficio();
    expect(beneficioService.deletarBeneficio).toHaveBeenCalledWith(MOCK_CARTAO[0], '12345678900');
    expect(component.cartaoBeneficio.beneficios).toEqual([MOCK_CARTAO[1]]);
    expect(component.possuiBeneficio).toBeTruthy();
  });

  it('Deve adicionar beneficio', () => {
    const formMock = {
      valid: true,
      value: {
        nome: 'Benefício C',
        descricao: 'Novo benefício',
        valor: 300,
      },
    } as unknown as NgForm;

    beneficioService.adicionarBeneficio.mockReturnValue(of([...MOCK_CARTAO, { id: 'b3', ...formMock.value }]));
    component.adicionarBeneficio(formMock);
    expect(beneficioService.adicionarBeneficio).toHaveBeenCalledWith(formMock.value, '12345678900');
    expect(component.cartaoBeneficio.beneficios).toHaveLength(3);
  });
});