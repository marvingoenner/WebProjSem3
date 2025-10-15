import { Component } from '@angular/core';

@Component({
  selector: 'app-root', // The main component used in index.html, is integrated with <app-root></app-root> in index.html
  templateUrl: './app.component.html', // Defines the associated HTML template
  standalone: false, 
  styleUrl: './app.component.css' // Links the CSS file for styling
})
export class AppComponent {
  title = 'angular-http'; // The title used for display purposes
}
