import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { FormsModule } from '@angular/forms';
import { RouterModule, Routes } from '@angular/router';
import { provideHttpClient } from '@angular/common/http';
import { AppComponent } from './app.component';
import { LoginComponent } from './login/login.component';
import { HTTP_INTERCEPTORS } from '@angular/common/http';
import { AuthInterceptorService } from './auth-interceptor.service';
import { HeaderComponent } from './header/header.component';
import { StartpageComponent } from './startpage/startpage.component';
import { RecipeSearchComponent } from './recipe-search/recipe-search.component';
import { RecipeManagementComponent } from './recipe-management/recipe-management.component';
import { FavoritesManagementComponent } from './favorites-management/favorites-management.component';
import { IngredientManagementComponent } from './ingredient-management/ingredient-management.component';
import { IngredientSearchComponent } from './ingredient-search/ingredient-search.component';
import { UserManagementComponent } from './user-management/user-management.component';

// Defines the application routes, order is important
const routes: Routes = [
  { path: 'login', component: LoginComponent },     // Login page (default start page)
  { path: 'start', component: StartpageComponent }, // Main page after login
  { path: 'recipe-search', component: RecipeSearchComponent }, // Recipe search & filtering
  { path: 'ingredient-search', component: IngredientSearchComponent }, // Ingredient search & filtering
  { path: 'recipe-management', component: RecipeManagementComponent }, // Recipe management
  { path: 'ingredient-management', component: IngredientManagementComponent }, //Ingredient Management
  { path: 'favorites', component: FavoritesManagementComponent }, // Favorite recipes
  { path: 'user-management', component: UserManagementComponent }, //User-management
  { path: '**', redirectTo: 'login' } // Redirects unknown routes to login
];

@NgModule({
  declarations: [
    AppComponent, // Main application component
    LoginComponent, // Handles user authentication
    HeaderComponent, // Navigation bar
    StartpageComponent, // Main landing page
    RecipeSearchComponent, // Recipe search functionality
    RecipeManagementComponent, // Recipe creation and management
    FavoritesManagementComponent, // User's favorite recipes
    IngredientManagementComponent, // Control Ingredients
    IngredientSearchComponent, // See the ingredients
    UserManagementComponent, //Admin users
  ],
  imports: [
    BrowserModule, // Required for browser rendering
    FormsModule, // Allows usage of forms in templates
    RouterModule.forRoot(routes), // Configures Angular routing
  ],
  providers: [
    provideHttpClient(), // Enables HTTP requests
    {
      provide: HTTP_INTERCEPTORS, // Adds authentication headers to API requests
      useClass: AuthInterceptorService,
      multi: true
    }
  ],
  bootstrap: [AppComponent] // Sets AppComponent as the root component
})
export class AppModule { }
