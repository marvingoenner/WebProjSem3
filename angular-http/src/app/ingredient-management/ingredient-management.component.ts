import { Component, OnInit } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { AuthService } from '../auth.service';
import { Ingredient } from './ingredient.model';

@Component({
  selector: 'app-ingredient-management',
  standalone: false,
  templateUrl: './ingredient-management.component.html',
  styleUrls: ['./ingredient-management.component.css']
})
export class IngredientManagementComponent implements OnInit {
  apiUrl: string = 'http://localhost:8080/api/ingredients'; // Backend URL
  selectedAction: string = 'create'; // Default action
  ingredients: Ingredient[] = []; // List of all ingredients

  // New ingredient
  newIngredient: Ingredient = {
    name: '',
    kcal: 0,
    fett: 0,
    kohlenhydrate: 0,
    zucker: 0,
    eiweiss: 0,
    salz: 0
  };

  // Edit ingredient
  selectedIngredientId?: number;
  ingredientToEdit?: Ingredient;

  // Delete ingredient
  deleteIngredientId?: number;
  deleteIngredientName?: string;

  constructor(private http: HttpClient, private authService: AuthService) {}

  ngOnInit(): void {
    this.loadIngredients();
  }

  private getHeaders(): HttpHeaders {
    return new HttpHeaders({
      'Authorization': this.authService.getToken(),
      'UserID': this.authService.getUserId()
    });
  }

  loadIngredients(): void {
    this.http.get<Ingredient[]>(this.apiUrl, { headers: this.getHeaders() }).subscribe(data => {
      this.ingredients = data;
    });
  }

  createIngredient(): void {
    this.http.post<Ingredient>(this.apiUrl, this.newIngredient, { headers: this.getHeaders() }).subscribe(() => {
      alert('Ingredient successfully created!');
      this.loadIngredients();
      this.resetCreateForm();
    });
  }

  resetCreateForm(): void {
    this.newIngredient = {
      name: '',
      kcal: 0,
      fett: 0,
      kohlenhydrate: 0,
      zucker: 0,
      eiweiss: 0,
      salz: 0
    };
  }

  loadIngredientForUpdate(): void {
    if (!this.selectedIngredientId) return;
    this.ingredientToEdit = this.ingredients.find(ing => ing.id === this.selectedIngredientId);
  }

  updateIngredient(): void {
    if (!this.ingredientToEdit) return;
    this.http.put<Ingredient>(`${this.apiUrl}/${this.ingredientToEdit.id}`, this.ingredientToEdit, { headers: this.getHeaders() }).subscribe(() => {
      alert('Ingredient successfully updated!');
      this.loadIngredients();
    });
  }

  loadIngredientNameForDelete(): void {
    if (!this.deleteIngredientId) {
      this.deleteIngredientName = undefined;
      return;
    }
    const ingredient = this.ingredients.find(ing => ing.id === this.deleteIngredientId);
    this.deleteIngredientName = ingredient ? ingredient.name : 'Not found';
  }

  deleteIngredient(): void {
    if (!this.deleteIngredientId) return;
    this.http.delete<void>(`${this.apiUrl}/${this.deleteIngredientId}`, { headers: this.getHeaders() }).subscribe(() => {
      alert('Ingredient successfully deleted!');
      this.loadIngredients();
      this.deleteIngredientId = undefined;
      this.deleteIngredientName = undefined;
    });
  }
}
