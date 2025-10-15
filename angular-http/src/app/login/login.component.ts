import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-login',
  standalone: false,
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  username: string = ''; // Stores the entered username
  password: string = ''; // Stores the entered password
  apiUrl: string = 'http://localhost:8080/api/users'; // Backend API URL for login and registration

  constructor(private httpClient: HttpClient, private router: Router, private authService: AuthService) {}

  onLogin() {
    // Sets HTTP headers for the request
    const headers = new HttpHeaders({
      'Content-Type': 'application/json', // Specifies that we send JSON
      'Accept': '*/*',                   // Accepts any response type
    });

    // Creates the request body with username and password
    const body = { username: this.username, password: this.password };

    // Sends an HTTP POST request to the backend API
    this.httpClient.post(`${this.apiUrl}/login`, body, { headers, observe: 'response' }).subscribe({
      next: (response: any) => {
        // Extracts message and authentication details from the response
        const message = response.body?.message; // Optional success message from API
        const token = response.headers.get('Authorization'); // Extracts the token from headers
        const userId = response.headers.get('UserID'); // Extracts user ID from headers

        if (token && userId) {
          console.log('Token and UserID before saving:', token, userId);
          
          // Saves the token and user ID in the authentication service
          this.authService.setToken(token);
          this.authService.setUserId(userId);
          this.authService.setUsername(this.username); // 🔹 Save username

          console.log('Login successful:', message);
          console.log('Received token:', token);
          console.log('Received UserID:', userId);

          // Redirects the user to the start page
          alert('Login successful!');
          this.router.navigate(['/start']);
        } else {
          alert('Error: Login failed or required data is missing.');
        }
      },
      error: (err) => {
        // Error handling: Shows an alert if login fails
        console.error('Login failed:', err);
        alert('Incorrect username or password.');
      }
    });
  }

  // 🔹 Registration method
  onRegister() {
    if (!this.username.trim() || !this.password.trim()) {
      alert('❌ Please enter a valid username and password!');
      return;
    }

    const body = { username: this.username, password: this.password };

    this.httpClient.post(`${this.apiUrl}/register`, body).subscribe({
      next: () => {
        alert('✅ Your account has been successfully created! You can now log in.');
        this.username = '';
        this.password = '';
      },
      error: (err) => {
        console.error('❌ Registration failed:', err);
        alert('❌ Registration failed. The username may already be taken.');
      }
    });
  }
}
