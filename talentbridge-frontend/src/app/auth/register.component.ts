import { Component } from "@angular/core";
import { AuthService } from "./auth.service";
import { Router } from "@angular/router";

@Component({
  selector: "app-register",
  template: `
    <div class="row justify-content-center">
      <div class="col-md-6">
        <h3>Register</h3>
        <div *ngIf="errorMessage" class="alert alert-danger" role="alert">
          {{ errorMessage }}
        </div>
        <form (ngSubmit)="register()">
          <div class="mb-3">
            <label class="form-label">Full Name</label>
            <input
              class="form-control"
              [(ngModel)]="fullName"
              name="fullName"
              required
            />
          </div>
          <div class="mb-3">
            <label class="form-label">Email</label>
            <input
              class="form-control"
              [(ngModel)]="email"
              name="email"
              required
            />
          </div>
          <div class="mb-3">
            <label class="form-label">Password</label>
            <input
              type="password"
              class="form-control"
              [(ngModel)]="password"
              name="password"
              required
            />
          </div>
          <button class="btn btn-primary" type="submit">Register</button>
          <p class="mt-3">
            Already have an account?
            <a routerLink="/login">Login</a>
          </p>
        </form>
      </div>
    </div>
  `,
})
export class RegisterComponent {
  fullName = "";
  email = "";
  password = "";
  errorMessage = "";

  constructor(
    private auth: AuthService,
    private router: Router,
  ) {}

  register() {
    this.errorMessage = "";
    if (!this.fullName || !this.email || !this.password) {
      this.errorMessage = "All fields are required";
      return;
    }
    
    this.auth
      .register({
        fullName: this.fullName,
        email: this.email,
        password: this.password,
      })
      .subscribe({
        next: () => {
          this.router.navigate(["/login"]);
        },
        error: (e) => {
          console.error("Registration error:", e);
          const errorMsg = e?.error?.error || e?.error?.message || e?.message || "Registration failed. Please try again.";
          this.errorMessage = errorMsg;
        },
      });
  }
}
