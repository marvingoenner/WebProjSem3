import { Component, OnInit } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { AuthService } from '../auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-header',
  standalone: false,
  templateUrl: './header.component.html',
  styleUrls: ['./header.component.css']
})
export class HeaderComponent implements OnInit {
  username: string | null = null; // Username is stored here
  private apiUrl = 'http://localhost:8080/api/users/'; // Base URL for user requests

  constructor(private authService: AuthService, private http: HttpClient, private router: Router) {}

  ngOnInit(): void {
    console.log("🔄 HeaderComponent is initializing");

    // 🔹 If the username changes (e.g., after login), it is automatically updated
    this.authService.getUsernameObservable().subscribe(username => {
      this.username = username;
      console.log("✅ Username updated:", this.username);
    });
  }

  // Checks if the user is logged in
  isLoggedIn(): boolean {
    return this.authService.getToken() !== '' && this.authService.getUserId() !== '';
  }

  // Logs the user out
  logout(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }

  // Navigates to the start page
  goToStart(): void {
    this.router.navigate(['/start']);
  }
}
