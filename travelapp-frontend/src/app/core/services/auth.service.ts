import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { Observable } from 'rxjs';
import { jwtDecode } from 'jwt-decode';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private baseUrl = 'http://localhost:8080/api/auth';

  constructor(
    private http: HttpClient,
    private router: Router
  ) {}

  // LOGIN
  login(data: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/login`, data);
  }

  // REGISTER
  register(user: any) {
    if (user.role === 'HOST') {
      return this.http.post(`${this.baseUrl}/register-host`, user);
    }
    return this.http.post(`${this.baseUrl}/register`, user);
  }

  // SAVE TOKEN
  saveToken(token: string) {

    // Clear previous session
    localStorage.clear();

    localStorage.setItem('token', token);
  }

  // GET TOKEN
  getToken(): string | null {
    return localStorage.getItem('token');
  }

  // CHECK LOGIN
  isLoggedIn(): boolean {
    return !!this.getToken();
  }

  // GET ROLE FROM JWT
  getRole(): string | null {

    const token = this.getToken();

    if (!token || token.split('.').length !== 3) {
      return null;
    }

    try {

      const decoded: any = jwtDecode(token);

      let role = decoded.role || decoded.roles || null;

      if (role && role.startsWith('ROLE_')) {
        role = role.replace('ROLE_', '');
      }

      return role;

    } catch (error) {

      console.error("Invalid JWT:", error);
      return null;

    }
  }

  // LOGOUT
  logout(){

    localStorage.clear();

    this.router.navigate(['/login']).then(()=>{
      window.location.reload();
    });

  }

}
