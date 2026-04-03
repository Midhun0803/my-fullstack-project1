import { Injectable } from '@angular/core';
import { CanActivate, ActivatedRouteSnapshot, Router } from '@angular/router';
import { AuthService } from '../services/auth.service';

@Injectable({
  providedIn: 'root'
})
export class AuthGuard implements CanActivate {

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  canActivate(route: ActivatedRouteSnapshot): boolean {

    // 1️⃣ Check login
    if (!this.authService.isLoggedIn()) {
      this.router.navigate(['/login']);
      return false;
    }

    // 2️⃣ Check role
    const expectedRoles = route.data['roles'];
    const userRole = this.authService.getRole();

    if (expectedRoles && !expectedRoles.includes(userRole)) {
      this.router.navigate(['/']);
      return false;
    }

    return true;
  }
}
