import { Component } from '@angular/core';
import { AuthService } from '../../../core/services/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-register',
  templateUrl: './register.component.html'
})
export class RegisterComponent {

  user = {
    name: '',
    email: '',
    password: '',
    role: 'USER'
  };

  message = '';

  constructor(private authService: AuthService,
              private router: Router) {}

onSubmit() {

  this.authService.register(this.user).subscribe({

    next: (res: any) => {

      console.log("Register Success:", res);

      // ✅ Success alert
      alert("Registration successful 🎉");

      // Redirect to login page
      this.router.navigate(['/login']);

    },

    error: (err) => {

      console.error("Register Error:", err);

      // ❌ Error alert
      alert(err.error?.message || "Registration failed ❌");

      this.message = err.error?.message || "Registration failed";

    }

  });

}
}
