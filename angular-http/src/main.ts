import { platformBrowserDynamic } from '@angular/platform-browser-dynamic';
import { AppModule } from './app/app.module';

// Bootstraps the Angular application with the main AppModule
platformBrowserDynamic().bootstrapModule(AppModule, {
  ngZoneEventCoalescing: true, // Optimizes Angular's change detection performance
})
  .catch(err => console.error(err)); // Logs errors in case bootstrapping fails
