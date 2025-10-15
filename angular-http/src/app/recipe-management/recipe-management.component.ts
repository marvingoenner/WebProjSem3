import { Component, OnInit } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { AuthService } from '../auth.service';
import { Recipe } from './recipe.model';
import { Ingredient } from './ingredient.model';

@Component({
  selector: 'app-recipe-management',
  standalone: false,
  templateUrl: './recipe-management.component.html',
  styleUrls: ['./recipe-management.component.css']
})
export class RecipeManagementComponent implements OnInit {
  recipeUrl: string = 'http://localhost:8080/api/recipes';
  ingredientUrl: string = 'http://localhost:8080/api/ingredients';
  availableIngredients: Ingredient[] = [];
  selectedIngredients: Ingredient[] = []; // Ingredients for the new recipe
  selectedIngredientId: string = ""; // To reset the dropdown
  selectedAction: string = 'create'; // Default action is to create a recipe
  selectedRecipeId?: number; // ID of the currently edited recipe
  availableRecipes: Recipe[] = []; // All available recipes for the dropdown menu
  deleteRecipeId?: number; // ID of the recipe to be deleted


  // new recipe object
  newRecipe: Recipe = {
    name: '',
    description: '',
    ingredients: []
  };

  constructor(private http: HttpClient, private authService: AuthService) { }

  ngOnInit(): void {
    this.loadIngredients();
    this.loadRecipes();
  }

  private getHeaders(): HttpHeaders {
    return new HttpHeaders({
      'Authorization': this.authService.getToken(),
      'UserID': this.authService.getUserId(),
      'Content-Type': 'application/json'
    });
  }

  // 🔹 Load recipes from server
  loadRecipes(): void {
    this.http.get<Recipe[]>(this.recipeUrl, { headers: this.getHeaders() }).subscribe(data => {
      this.availableRecipes = data;
    });
  }

  // 🔹 Load ingredients from server
  loadIngredients(): void {
    this.http.get<Ingredient[]>(this.ingredientUrl, { headers: this.getHeaders() }).subscribe(data => {
      this.availableIngredients = data;
    });
  }

  //Create Recipe

  // 🔹 Add ingredients if not already added
  addIngredientToNewRecipe(): void {
    const ingredientId = Number(this.selectedIngredientId);
    if (!ingredientId) return;

    const ingredient = this.availableIngredients.find(i => i.id === ingredientId);
    if (ingredient && !this.selectedIngredients.some(i => i.id === ingredient.id)) {
      this.selectedIngredients.push(ingredient);
    } else {
      alert("Diese Zutat wurde bereits hinzugefügt oder ist ungültig.");
    }

    // 🔹 Dropdown reset
    this.selectedIngredientId = "";
  }


  removeIngredientFromNewRecipe(ingredientId: number): void {
    this.selectedIngredients = this.selectedIngredients.filter(i => i.id !== ingredientId);
  }

  // Create Recipe
  createRecipe(): void {
    if (!this.newRecipe.name.trim()) {
      alert('❌ Bitte gib einen Rezeptnamen ein!');
      return;
    }

    if (!this.newRecipe.description.trim()) {
      alert('❌ Bitte gib eine Beschreibung ein!');
      return;
    }

    if (this.selectedIngredients.length < 1) {
      alert('❌ Bitte füge mindestens eine Zutat hinzu!');
      return;
    }

    const recipeData = {
      name: this.newRecipe.name,
      description: this.newRecipe.description,
      ingredients: this.selectedIngredients.map(ingredient => ({ id: ingredient.id }))
    };

    this.http.post<Recipe>(this.recipeUrl, recipeData, { headers: this.getHeaders() }).subscribe({
      next: () => {
        alert('✅ Rezept erfolgreich erstellt!');
        this.resetCreateForm();
      },
      error: (err) => {
        console.error('❌ Fehler beim Erstellen des Rezepts:', err);
        alert('Das Rezept konnte nicht erstellt werden.');
      }
    });
  }

  resetCreateForm(): void {
    this.newRecipe = { name: '', description: '', ingredients: [] };
    this.selectedIngredients = [];
    this.selectedRecipeId = undefined;
  }

  //Update Recipe

  loadRecipeForUpdate(): void {
    if (!this.selectedRecipeId) return;

    this.http.get<Recipe>(`${this.recipeUrl}/${this.selectedRecipeId}`, { headers: this.getHeaders() })
      .subscribe(recipe => {
        this.newRecipe = { ...recipe };
        this.selectedIngredients = [...recipe.ingredients];
      });
  }

  updateRecipe(): void {
    if (!this.selectedRecipeId) {
      alert('❌ Kein Rezept zum Aktualisieren ausgewählt!');
      return;
    }

    const updateData = {
      name: this.newRecipe.name,
      description: this.newRecipe.description,
      ingredients: this.selectedIngredients.map(ingredient => ({ id: ingredient.id }))
    };

    this.http.put<Recipe>(`${this.recipeUrl}/${this.selectedRecipeId}`, updateData, { headers: this.getHeaders() })
      .subscribe({
        next: () => {
          alert('✅ Rezept erfolgreich aktualisiert!');
          this.loadRecipes();
          this.resetCreateForm();
        },
        error: (err) => {
          console.error('❌ Fehler beim Aktualisieren des Rezepts:', err);
          alert('Das Rezept konnte nicht aktualisiert werden.');
        }
      });
  }

  //Delete Recipe
  deleteRecipe(): void {
    if (!this.deleteRecipeId) {
      alert('❌ Kein Rezept zum Löschen ausgewählt!');
      return;
    }

    this.http.delete<void>(`${this.recipeUrl}/${this.deleteRecipeId}`, { headers: this.getHeaders() })
      .subscribe({
        next: () => {
          alert('🗑 Rezept erfolgreich gelöscht!');
          this.loadRecipes();
          this.deleteRecipeId = undefined;
        },
        error: (err) => {
          console.error('❌ Fehler beim Löschen des Rezepts:', err);
          alert('Das Rezept konnte nicht gelöscht werden.');
        }
      });
  }

}
