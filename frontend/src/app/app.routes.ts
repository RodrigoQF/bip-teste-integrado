import { Routes } from '@angular/router';

export const routes: Routes = [
    { path: '', pathMatch: 'full', redirectTo: 'login' },
    {
        path: 'login',
        loadComponent: () => import('./modules/login/login-component').then((m) => m.LoginComponent)
    },
    {
    path: 'cartao-beneficio',
    loadComponent: () => import('./modules/cartao-beneficio/cartao-beneficio-component').then((m) => m.CartaoBeneficioComponent)
    },
    {
        path: 'pagina-erro',
        loadComponent: () => import('./shared/errors/erros-generico/erros-component').then((m) => m.ErrosComponent)
    }
];
