import { Component, OnInit } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { AuthService } from '../auth.service';
import { Ingredient } from './ingredient.model'; // Import your Ingredient model

@Component({
  selector: 'app-ingredient-search',
  standalone: false,
  templateUrl: './ingredient-search.component.html',
  styleUrls: ['./ingredient-search.component.css']
})
export class IngredientSearchComponent implements OnInit {
  apiUrl: string = 'http://localhost:8080/api/ingredients'; // Backend API URL
  ingredients: Ingredient[] = []; // List of ingredients

  constructor(private http: HttpClient, private authService: AuthService) {}

  ngOnInit(): void {
    this.loadIngredients(); // Load ingredients on initialization
  }

  // Function to create the auth header
  private getHeaders(): HttpHeaders {
    return new HttpHeaders({
      'Authorization': this.authService.getToken(),
      'UserID': this.authService.getUserId()
    });
  }

  // Load ingredients from the backend
  loadIngredients(): void {
    this.http.get<Ingredient[]>(this.apiUrl, { headers: this.getHeaders() }).subscribe({
      next: (data) => {
        this.ingredients = data; // Store ingredients
        console.log('Ingredients successfully loaded:', this.ingredients);
      },
      error: (err) => {
        console.error('Error loading ingredients:', err);
        alert('Failed to load ingredients.');
      }
    });
  }
}
