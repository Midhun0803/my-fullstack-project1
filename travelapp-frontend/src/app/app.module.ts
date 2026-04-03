import { BrowserModule } from '@angular/platform-browser';
import { NgModule } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule, HTTP_INTERCEPTORS } from '@angular/common/http';

import { AppComponent } from './app.component';
import { AppRoutingModule } from './app-routing.module';
import { LoginComponent } from './features/auth/login/login.component';
import { RegisterComponent } from './features/auth/register/register.component';
import { HomeComponent } from './features/home/home.component';
import { NavbarComponent } from './shared/navbar/navbar.component';
import { CreateListingComponent } from './features/listings/create-listing/create-listing.component';
import { MyBookingsComponent } from './features/bookings/my-bookings/my-bookings.component';
import { AuthInterceptor } from './core/interceptors/auth.interceptor';
import { ListingsComponent } from './features/listings/listings/listings.component';
import { HostBookingsComponent } from './features/bookings/host-bookings/host-bookings.component';
import { PaymentComponent } from './features/payment/payment/payment.component';
import { AdminDashboardComponent } from './features/admin/admin-dashboard/admin-dashboard.component';
import { UsersComponent } from './features/admin/users/users.component';
import { BookingsComponent } from './features/admin/bookings/bookings.component';
import { PaymentsComponent } from './features/admin/payments/payments.component';
import { AdminLayoutComponent } from './features/admin/admin-layout/admin-layout.component';
import { HostDashboardComponent } from './features/host/host-dashboard/host-dashboard.component';
import { ListingDetailsComponent } from './features/listings/listing-details/listing-details.component';
import { ProfileComponent } from './features/profile/profile.component';
import { FavoritesComponent } from './features/favorites/favorites.component';
import { ManageRoomsComponent } from './features/rooms/manage-rooms/manage-rooms.component';
import { HostsComponent } from './features/admin/hosts/hosts.component';
import { TransactionsComponent } from './features/admin/transactions/transactions.component';
import { AdminListingsComponent } from './features/admin/admin-listings/admin-listings.component';
import { HostProfileComponent } from './features/host/host-profile/host-profile.component';


@NgModule({
  declarations: [
    AppComponent,
    LoginComponent,
    RegisterComponent,
    HomeComponent,
    NavbarComponent,
    CreateListingComponent,
    MyBookingsComponent,
    ListingsComponent,
    HostBookingsComponent,
    PaymentComponent,
    AdminDashboardComponent,
    UsersComponent,
    BookingsComponent,
    PaymentsComponent,
    AdminLayoutComponent,
    HostDashboardComponent,
    ListingDetailsComponent,
    ProfileComponent,
    FavoritesComponent,
    ManageRoomsComponent,
    HostsComponent,
    TransactionsComponent,
    AdminListingsComponent,
    HostProfileComponent
  ],
  imports: [
    BrowserModule,
    FormsModule,
    HttpClientModule,
    AppRoutingModule,
    ReactiveFormsModule
  ],
  providers: [
    { provide: HTTP_INTERCEPTORS, useClass: AuthInterceptor, multi: true }
  ],
  bootstrap: [AppComponent]
})
export class AppModule { }
