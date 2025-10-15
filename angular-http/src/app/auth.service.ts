import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private token: string = '';
  private userId: string = '';
  private usernameSubject = new BehaviorSubject<string | null>(null); // 🔹 Observable für Username

  // 🔹 Stores Token & User-ID
  setToken(token: string): void {
    this.token = token;
    console.log('✅ Token gespeichert:', this.token);
  }

  setUserId(userId: string): void {
    this.userId = userId;
    console.log('✅ UserID gespeichert:', this.userId);
  }

  getToken(): string {
    return this.token;
  }

  getUserId(): string {
    return this.userId;
  }
  
  // 🔹 Store Username & Observable synchronize 
  setUsername(username: string) {
    localStorage.setItem('username', username);
    this.usernameSubject.next(username);
  }

  
  getUsername(): string | null {
    return localStorage.getItem('username');
  }

  getUsernameObservable() {
    return this.usernameSubject.asObservable();
  }

  logout(): void {
    console.log('🚪 Logout ausgeführt.');
    console.log('Vorher: Token:', this.token, 'UserID:', this.userId);

    this.token = ''; // Token delete delete from header
    this.userId = ''; // UserID delete from header

    console.log('Nachher: Token:', this.token, 'UserID:', this.userId);
  }
}
