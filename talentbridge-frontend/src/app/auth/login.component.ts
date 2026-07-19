import { Component } from "@angular/core";
import { AuthService } from "./auth.service";
import { Router } from "@angular/router";

@Component({
  selector: "app-login",
  template: `
    <div class="row justify-content-center">
      <div class="col-md-6">
        <h3>Login</h3>
        <form (ngSubmit)="login()">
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
          <button class="btn btn-primary" type="submit">Login</button>
        </form>
      </div>
    </div>
  `,
})
export class LoginComponent {
  email = "";
  password = "";

  constructor(
    private auth: AuthService,
    private router: Router,
  ) {}

  login() {
    this.auth.login(this.email, this.password).subscribe({
      next: () => this.router.navigate(["/"]),
      error: (err) => alert(err.error?.error || "Login failed"),
    });
  }
}
