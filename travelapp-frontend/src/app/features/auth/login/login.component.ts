import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {

  loginData = {
    email: '',
    password: ''
  };

  errorMessage = '';

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  onSubmit() {

    // 🔥 Clear old session before login
    localStorage.clear();

   this.authService.login(this.loginData).subscribe({

  next: (res) => {

    this.authService.saveToken(res.token);

    const role = this.authService.getRole();

    console.log("Detected Role:", role);

    alert("Login successful");

    if (role === 'ADMIN') {
      this.router.navigate(['/admin']).then(()=>{
        window.location.reload();
      });
    }

    else if (role === 'HOST') {
      this.router.navigate(['/host-dashboard']).then(()=>{
        window.location.reload();
      });
    }

    else if (role === 'USER') {
      this.router.navigate(['/']).then(()=>{
        window.location.reload();
      });
    }

    else {
      this.router.navigate(['/']);
    }
  },

error: (err) => {

  console.log("Login error:", err);

  const message = err.error?.message || "Invalid email or password";

  alert(message);

  this.errorMessage = message;

}

});
  }

}
