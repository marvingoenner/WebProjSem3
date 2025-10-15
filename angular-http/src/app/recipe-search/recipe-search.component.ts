import { Component, OnInit } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { AuthService } from '../auth.service';
import { Recipe } from './recipe.model';
import { ChangeDetectorRef } from '@angular/core';

@Component({
  selector: 'app-recipe-search',
  standalone: false,
  templateUrl: './recipe-search.component.html',
  styleUrls: ['./recipe-search.component.css']
})
export class RecipeSearchComponent implements OnInit {
  recipes: Recipe[] = [];
  favoriteRecipes: Set<number> = new Set(); // Set for better performance
  apiUrl: string = 'http://localhost:8080/api/graphql'; // GraphQL endpoint
  userApiUrl: string = 'http://localhost:8080/api/users'; // API for favorites
  loadingFavorites: boolean = true; // ✅ New variable for loading state

  // Fields the user can select
  availableFields: { key: string, label: string }[] = [
    { key: 'id', label: 'ID' },
    { key: 'name', label: 'Name' },
    { key: 'description', label: 'Description' },
    { key: 'kcal', label: 'Calories' },
    { key: 'fett', label: 'Fat' },
    { key: 'kohlenhydrate', label: 'Carbohydrates' },
    { key: 'zucker', label: 'Sugar' },
    { key: 'eiweiss', label: 'Protein' },
    { key: 'salz', label: 'Salt' },
    { key: 'ingredients', label: 'Ingredients' }
  ];

  // Ingredient fields
  availableIngredientFields: { key: string, label: string }[] = [
    { key: 'id', label: 'ID' },
    { key: 'name', label: 'Name' },
    { key: 'kcal', label: 'Calories' },
    { key: 'fett', label: 'Fat' },
    { key: 'kohlenhydrate', label: 'Carbohydrates' },
    { key: 'zucker', label: 'Sugar' },
    { key: 'eiweiss', label: 'Protein' },
    { key: 'salz', label: 'Salt' }
  ];

  // Search parameters
  searchParams: any = {
    name: '',
    descriptionContains: '',
    ingredient: '',
    maxEiweiss: null,
    maxFett: null,
    maxKcal: null,
    maxKohlenhydrate: null,
    maxZucker: null,
    maxSalz: null,
    minEiweiss: null,
    minKcal: null,
    minFett: null,
    minKohlenhydrate: null,
    minZucker: null
  };

  selectedFields: Set<string> = new Set(['id', 'name', 'description', 'ingredients']);
  selectedIngredientFields: Set<string> = new Set(['id', 'name'])

  constructor(private http: HttpClient, private authService: AuthService, private cdRef: ChangeDetectorRef) { }

  ngOnInit(): void {
    this.loadFavorites(() => {
      this.loadRecipes();
    });
  }

  private getHeaders(): HttpHeaders {
    return new HttpHeaders({
      'Authorization': this.authService.getToken(),
      'UserID': this.authService.getUserId(),
      'Content-Type': 'application/json'
    });
  }

  // 🔹 Load recipes with filters
  loadRecipes(): void {
    let fields = Array.from(this.selectedFields).join(' ');
    if (this.selectedFields.has('ingredients')) {
      fields = fields.replace('ingredients', `ingredients { id name kcal fett kohlenhydrate salz zucker eiweiss }`);
    }

    // Remove filters from searchParams that are NULL or empty
    let variables: any = {};
    let hasFilters = false;

    Object.keys(this.searchParams).forEach(key => {
      if (this.searchParams[key] !== null && this.searchParams[key] !== '') {
        variables[key] = this.searchParams[key];
        hasFilters = true;
      }
    });

    const query = {
      query: `query MyQuery($descriptionContains: String, $ingredient: String, $maxEiweiss: Float, $maxFett: Float, $maxKcal: Float, $maxKohlenhydrate: Float, $maxZucker: Float, $maxSalz: Float, $minEiweiss: Float, $minKcal: Float, $minFett: Float, $minKohlenhydrate: Float, $minZucker: Float, $name: String) { 
      searchRecipes(descriptionContains: $descriptionContains, ingredient: $ingredient, maxEiweiss: $maxEiweiss, maxFett: $maxFett, maxKcal: $maxKcal, maxKohlenhydrate: $maxKohlenhydrate, maxZucker: $maxZucker, maxSalz: $maxSalz, minEiweiss: $minEiweiss, minKcal: $minKcal, minFett: $minFett, minKohlenhydrate: $minKohlenhydrate, minZucker: $minZucker, name: $name) { 
        ${fields}
      }
    }`,
      variables: hasFilters ? variables : {} // 🔹 Prevents empty variables if no filters are active.
    };

    this.http.post<{ data: { searchRecipes: Recipe[] } }>(this.apiUrl, query, { headers: this.getHeaders() })
      .subscribe({
        next: (response) => {
          this.recipes = response.data.searchRecipes;
          console.log('Loaded filtered recipes:', this.recipes);
        },
        error: (err) => {
          console.error('Error loading recipes:', err);
        }
      });
  }

  resetFilters(): void {
    this.searchParams = {
      name: '',
      descriptionContains: '',
      ingredient: '',
      maxEiweiss: null,
      maxFett: null,
      maxKcal: null,
      maxKohlenhydrate: null,
      maxZucker: null,
      maxSalz: null,
      minEiweiss: null,
      minKcal: null,
      minFett: null,
      minKohlenhydrate: null,
      minZucker: null
    };
  }

  // 🔹 Toggle recipe fields
  toggleField(field: string): void {
    if (this.selectedFields.has(field)) {
      this.selectedFields.delete(field);
    } else {
      this.selectedFields.add(field);
    }
    this.loadRecipes(); // Update query after every change
  }

  // 🔹 Toggle ingredient fields
  toggleIngredientField(field: string): void {
    if (this.selectedIngredientFields.has(field)) {
      this.selectedIngredientFields.delete(field);
    } else {
      this.selectedIngredientFields.add(field);
    }
    this.loadRecipes(); // Update query
  }

  // Favorite Button
  // 🔹 Retrieve favorites from the API
  loadFavorites(callback?: () => void): void {
    const userId = this.authService.getUserId();
    if (!userId) {
      this.favoriteRecipes.clear();
      this.loadingFavorites = false;
      this.cdRef.detectChanges();
      return;
    }

    this.http.get<number[]>(`${this.userApiUrl}/${userId}/favorites`, { headers: this.getHeaders() }).subscribe({
      next: (data) => {
        this.favoriteRecipes = new Set(data);
        console.log('✅ Favorites successfully loaded:', this.favoriteRecipes);
        this.loadingFavorites = false;
        this.cdRef.detectChanges(); // Update UI
        if (callback) callback();
      },
      error: (err) => {
        console.error('❌ Error loading favorites:', err);
        this.favoriteRecipes.clear();
        this.loadingFavorites = false;
        this.cdRef.detectChanges();
        if (callback) callback();
      }
    });
  }

  // 🔹 Mark recipe as favorite
  addToFavorites(recipeId: number | undefined): void {
    if (recipeId === undefined) return;
    const userId = this.authService.getUserId();
    if (!userId || this.favoriteRecipes.has(recipeId)) return;

    const requestBody = { recipeId };
    this.http.post(`${this.userApiUrl}/${userId}/favorites`, requestBody, { headers: this.getHeaders() }).subscribe({
      next: () => {
        this.favoriteRecipes.add(recipeId);
        console.log('✅ Recipe added to favorites:', recipeId);
        this.cdRef.detectChanges();
      },
      error: (err) => {
        console.error('❌ Error adding to favorites:', err);
      }
    });
  }
  // Check if the recipe is marked as a favorite
  isFavorite(recipeId: number | undefined): boolean {
    if (recipeId === undefined) return false; // If the ID is missing, return false
    return this.favoriteRecipes.has(recipeId);
  }

  // Remove a recipe from favorites
  removeFromFavorites(recipeId: number | undefined): void {
    if (recipeId === undefined) return;
    const userId = this.authService.getUserId();
    if (!userId) return;

    this.http.delete(`${this.userApiUrl}/${userId}/favorites/${recipeId}`, { headers: this.getHeaders() }).subscribe({
      next: () => {
        this.favoriteRecipes.delete(recipeId);
        console.log('❌ Recipe removed from favorites:', recipeId);
        this.cdRef.detectChanges();
      },
      error: (err) => {
        console.error('❌ Error removing from favorites:', err);
      }
    });
  }

}
