import { Routes } from '@angular/router';
import { HomeComponent } from './home/home.component';
import { ReactFormComponent } from './react-form/react-form.component';

export const routes: Routes = [
  { path: 'home', component: HomeComponent },
  { path: 'reactform', component: ReactFormComponent },

  { path: '', redirectTo: 'reactform', pathMatch: 'full' },
  { path: '**', component: ReactFormComponent },
];
