import { Component, OnInit } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-user-management',
  standalone: false,
  templateUrl: './user-management.component.html',
  styleUrls: ['./user-management.component.css']
})
export class UserManagementComponent implements OnInit {
  users: any[] = []; // Stores the list of users
  selectedFields: string[] = []; // Fields selected by the user
  allFields: string[] = ['username', 'recipes', 'id']; // All possible fields for display
  apiUrl = 'http://localhost:8080/api/users'; // Base URL for the User API
  authToken = ''; // Authentication token
  userId = ''; // ID of the logged-in user

  constructor(private http: HttpClient, private authService: AuthService) {}

  ngOnInit(): void {
    this.userId = this.authService.getUserId();
    this.authToken = this.authService.getToken();

    if (!this.userId || !this.authToken) {
      alert("⚠ Please log in to manage users.");
      return;
    }

    this.fetchUsers();
  }

  // 🔹 Fetch users (GraphQL query)
  fetchUsers(): void {
    const requestBody = {
      "query": `query MyQuery { allUsers { ${this.selectedFields.join(" ")} } }`,
      "variables": {}
    };

    const headers = {
      'Content-Type': 'application/json',
      'Authorization': `Bearer ${this.authToken}`,
      'UserID': this.userId
    };

    this.http.post('http://localhost:8080/api/graphql', requestBody, { headers })
      .subscribe({
        next: (response: any) => {
          console.log('✅ Users successfully loaded:', response);
          this.users = response.data.allUsers;
        },
        error: (err) => {
          console.error('❌ Error loading users:', err);
          alert('Users could not be loaded.');
        }
      });
  }

  // 🔹 Create a new user (POST)
  createUser(username: string, password: string, recipes: number[]): void {
    if (this.userId !== "1") {
      alert("❌ Only User 1 can create new users!");
      return;
    }

    const newUser = {
      "username": username,
      "password": password,
      "recipes": recipes
    };

    const headers = {
      'Content-Type': 'application/json',
      'Authorization': `Bearer ${this.authToken}`,
      'UserID': this.userId
    };

    this.http.post(this.apiUrl, newUser, { headers })
      .subscribe({
        next: () => {
          alert(`✅ User ${username} successfully created!`);
          this.fetchUsers();
        },
        error: (err) => {
          console.error('❌ Error creating user:', err);
          alert('User could not be created.');
        }
      });
  }

  // 🔹 Update a user (PUT)
  updateUser(userIdToUpdate: string, username: string, password: string, recipes: number[]): void {
    if (this.userId !== "1") {
      alert("❌ Only User 1 can update users!");
      return;
    }

    const updatedUser = {
      "username": username,
      "password": password,
      "recipes": recipes
    };

    const headers = {
      'Content-Type': 'application/json',
      'Authorization': `Bearer ${this.authToken}`,
      'UserID': this.userId
    };

    this.http.put(`${this.apiUrl}/${userIdToUpdate}`, updatedUser, { headers })
      .subscribe({
        next: () => {
          alert(`✅ User ${username} successfully updated!`);
          this.fetchUsers();
        },
        error: (err) => {
          console.error('❌ Error updating user:', err);
          alert('User could not be updated.');
        }
      });
  }

  // 🔹 Delete a user (DELETE)
  deleteUser(userIdToDelete: string): void {
    if (userIdToDelete === "1") {
      alert("❌ The admin user (ID 1) cannot be deleted!");
      return;
    }

    if (this.userId !== "1") {
      alert("❌ Only User 1 can delete users!");
      return;
    }

    const headers = {
      'Content-Type': 'application/json',
      'Authorization': `Bearer ${this.authToken}`,
      'UserID': this.userId
    };

    this.http.delete(`${this.apiUrl}/${userIdToDelete}`, { headers })
      .subscribe({
        next: () => {
          alert(`🗑 User with ID ${userIdToDelete} has been deleted.`);
          this.fetchUsers();
        },
        error: (err) => {
          console.error('❌ Error deleting user:', err);
          alert('User could not be deleted.');
        }
      });
  }

  // 🔹 Toggle field selection
  toggleField(field: string): void {
    if (this.selectedFields.includes(field)) {
      this.selectedFields = this.selectedFields.filter(f => f !== field);
    } else {
      this.selectedFields.push(field);
    }
  }

  // 🔹 Convert a comma-separated string to an array of numbers
  convertToNumberArray(value: string): number[] {
    if (!value) return []; // If no value is entered, return an empty array
    return value.split(',').map(v => parseInt(v.trim(), 10)).filter(v => !isNaN(v));
  }
}
