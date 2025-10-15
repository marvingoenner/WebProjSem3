import { Injectable } from '@angular/core';
import { HttpRequest, HttpHandler, HttpEvent, HttpInterceptor } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AuthService } from './auth.service';

@Injectable()
export class AuthInterceptorService implements HttpInterceptor {

  constructor(private authService: AuthService) {}

  intercept(request: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
    const token = this.authService.getToken(); // Retrieves the authentication token
    const userId = this.authService.getUserId(); // Retrieves the user ID
  
    console.log('Interceptor triggered:');
    console.log('Token:', token);
    console.log('UserID:', userId);
  
    if (token && userId) {
      // Clone the request and add Authorization and UserID headers
      request = request.clone({
        setHeaders: {
          Authorization: `Bearer ${token}`, // Ensures proper format for API authentication
          UserID: userId
        }
      });
      console.log('Headers added:', request.headers);
    } else {
      console.warn('Token or UserID missing. Headers not added.');
    }
  
    return next.handle(request);
  }
}
