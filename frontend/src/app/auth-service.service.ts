import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class AuthServiceService {

  private isLoggedIn: boolean = false;

  constructor(private httpClient: HttpClient) {}
}
