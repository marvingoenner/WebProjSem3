import { Component, OnInit } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { AuthService } from '../auth.service';
import { Recipe } from '../recipe-search/recipe.model';

@Component({
  selector: 'app-favorites-management',
  standalone: false,
  templateUrl: './favorites-management.component.html',
  styleUrls: ['./favorites-management.component.css']
})
export class FavoritesManagementComponent implements OnInit {
  favorites: Recipe[] = [];
  mostFavoriteRecipes: Recipe[] = [];
  apiUrl: string = 'http://localhost:8080/api/graphql';
  apiusersUrl: string = 'http://localhost:8080/api';
  userId: string = '';
  mostFavoriteAmount: number = 5; // default
  selectedFields: Set<string> = new Set(['id', 'name', 'description', 'ingredients']);
  // Dropdown-options
  favoriteType: string = 'personal'; 

  availableFields: { key: string, label: string }[] = [
    { key: 'id', label: 'ID' },
    { key: 'name', label: 'Name' },
    { key: 'description', label: 'Beschreibung' },
    { key: 'kcal', label: 'Kalorien' },
    { key: 'fett', label: 'Fett' },
    { key: 'kohlenhydrate', label: 'Kohlenhydrate' },
    { key: 'zucker', label: 'Zucker' },
    { key: 'eiweiss', label: 'Eiweiß' },
    { key: 'salz', label: 'Salz' },
    { key: 'ingredients', label: 'Zutaten' }
  ];

  constructor(private http: HttpClient, private authService: AuthService) { }

  ngOnInit(): void {
    this.userId = this.authService.getUserId();
    if (this.userId) {
      this.loadFavorites();
    }
    this.loadMostFavoriteRecipes();
  }

  private getHeaders(): HttpHeaders {
    return new HttpHeaders({
      'Authorization': this.authService.getToken(),
      'UserID': this.userId
    });
  }

  updateFavorites(): void {
    if (this.favoriteType === 'personal') {
      this.loadFavorites();
    } else {
      this.loadMostFavoriteRecipes();
    }
  }


  //My favorites

  loadFavorites(): void {
    this.http.get<number[]>(`${this.apiusersUrl}/users/${this.userId}/favorites`, { headers: this.getHeaders() }).subscribe({
      next: (recipeIds) => {
        this.favorites = [];
        recipeIds.forEach((id) => {
          this.http.get<Recipe>(`${this.apiusersUrl}/recipes/${id}`, { headers: this.getHeaders() }).subscribe({
            next: (recipe) => {
              this.favorites.push(recipe);
            },
            error: (err) => {
              console.error(`Fehler beim Laden des Rezepts ${id}:`, err);
            }
          });
        });
      },
      error: (err) => {
        console.error('Fehler beim Laden der Favoriten:', err);
      }
    });
  }

  // remove recipe from favorites
  removeFavorite(recipeId: number | undefined): void {
    if (recipeId === undefined) {
      console.error('Fehler: Rezept hat keine gültige ID!');
      return;
    }

    this.http.delete(`${this.apiusersUrl}/users/${this.userId}/favorites/${recipeId}`, { headers: this.getHeaders() }).subscribe({
      next: () => {
        this.favorites = this.favorites.filter(recipe => recipe.id !== recipeId);
        alert('Rezept wurde erfolgreich aus den Favoriten entfernt!');
      },
      error: (err) => {
        console.error('Fehler beim Entfernen des Rezepts aus den Favoriten:', err);
        alert('Rezept konnte nicht entfernt werden.');
      }
    });
  }


  //Most favorite recipes
  loadMostFavoriteRecipes(): void {
    let fields = Array.from(this.selectedFields).join(' ');

    if (this.selectedFields.has('ingredients')) {
      fields = fields.replace(
        'ingredients',
        `ingredients { id name kcal fett kohlenhydrate salz zucker eiweiss }`
      );
    }

    const query = {
      query: `query MyQuery($amount: Int!) { getMostFavoriteRecipes(amount: $amount) { ${fields} } }`,
      variables: { amount: this.mostFavoriteAmount }
    };

    this.http.post<{ data: { getMostFavoriteRecipes: Recipe[] } }>(this.apiUrl, query, { headers: this.getHeaders() })
      .subscribe({
        next: (response) => {
          this.mostFavoriteRecipes = response.data.getMostFavoriteRecipes;
          console.log('Most Favorite Recipes erfolgreich geladen:', this.mostFavoriteRecipes);
        },
        error: (err) => {
          console.error('Fehler beim Laden der beliebtesten Rezepte:', err);
        }
      });
  }

  // 🔹 Toggle-function for field selection
  toggleField(field: string): void {
    if (this.selectedFields.has(field)) {
      this.selectedFields.delete(field);
    } else {
      this.selectedFields.add(field);
    }
    this.loadMostFavoriteRecipes(); // synchronizes request
  }

}
