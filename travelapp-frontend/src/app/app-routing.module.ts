import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { LoginComponent } from './features/auth/login/login.component';
import { RegisterComponent } from './features/auth/register/register.component';
import { HomeComponent } from './features/home/home.component';

import { CreateListingComponent } from './features/listings/create-listing/create-listing.component';
import { ListingsComponent } from './features/listings/listings/listings.component';

import { MyBookingsComponent } from './features/bookings/my-bookings/my-bookings.component';
import { HostBookingsComponent } from './features/bookings/host-bookings/host-bookings.component';

import { PaymentComponent } from './features/payment/payment/payment.component';

import { HostDashboardComponent } from './features/host/host-dashboard/host-dashboard.component';

import { AdminLayoutComponent } from './features/admin/admin-layout/admin-layout.component';
import { AdminDashboardComponent } from './features/admin/admin-dashboard/admin-dashboard.component';
import { UsersComponent } from './features/admin/users/users.component';
import { BookingsComponent } from './features/admin/bookings/bookings.component';
import { PaymentsComponent } from './features/admin/payments/payments.component';


import { AuthGuard } from './core/guards/auth.guard';
import { ListingDetailsComponent } from './features/listings/listing-details/listing-details.component';
import { ProfileComponent } from './features/profile/profile.component';
import { FavoritesComponent } from './features/favorites/favorites.component';
import { HostsComponent } from './features/admin/hosts/hosts.component';
import { TransactionsComponent } from './features/admin/transactions/transactions.component';
import { AdminListingsComponent } from './features/admin/admin-listings/admin-listings.component';
import { HostProfileComponent } from './features/host/host-profile/host-profile.component';


const routes: Routes = [

{ path: '', redirectTo: 'home', pathMatch: 'full' },

{ path: 'home', component: HomeComponent },
{ path: 'login', component: LoginComponent },
{ path: 'register', component: RegisterComponent },

{
  path: 'create-listing',
  component: CreateListingComponent,
  canActivate: [AuthGuard],
  data: { roles: ['HOST','ADMIN'] }
},

{
  path: 'listings',
  component: ListingsComponent,
  canActivate: [AuthGuard],
  data: { role: 'HOST' }
},

{
  path: 'edit-listing/:id',
  component: CreateListingComponent,
  canActivate: [AuthGuard],
  data: { role: 'HOST' }
},

{
  path: 'my-bookings',
  component: MyBookingsComponent,
  canActivate: [AuthGuard],
  data: { role: 'USER' }
},

{
  path: 'host-bookings',
  component: HostBookingsComponent,
  canActivate: [AuthGuard],
  data: { role: 'HOST' }
},

{
  path: 'host-dashboard',
  component: HostDashboardComponent,
  canActivate: [AuthGuard],
  data: { role: 'HOST' }
},

{
  path: 'payment/:id',
  component: PaymentComponent
},

{
  path: 'listing/:id',
  component: ListingDetailsComponent
},

{
path:'profile',
component:ProfileComponent
},

{
path:'favorites',
component:FavoritesComponent
},

{
  path: 'host-profile',
  component: HostProfileComponent,
  canActivate: [AuthGuard],
  data: { roles: ['HOST'] }
},

/* ---------------- ADMIN ROUTES ---------------- */

{
  path:'admin',
  component:AdminLayoutComponent,
  canActivate:[AuthGuard],
  data:{ role:'ADMIN' },

  children:[

    { path:'dashboard', component:AdminDashboardComponent },
    { path:'users', component:UsersComponent },
    { path:'hosts', component:HostsComponent },
    { path:'listings', component:AdminListingsComponent },
    { path:'bookings', component:BookingsComponent },
    { path:'transactions', component:TransactionsComponent },
    

    { path:'', redirectTo:'dashboard', pathMatch:'full' }

  ]
}
];


@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
