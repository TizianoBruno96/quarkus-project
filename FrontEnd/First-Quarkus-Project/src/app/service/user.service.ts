import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { MyUserDTORequest } from '../Entities/dto_requests/my-user-dtorequest';
import { MyUserDTOResponse } from '../Entities/dto_responses/my-user-dtoresponse';

@Injectable({
  providedIn: 'root'
})
export class UserService {

  public apiUrl = 'http://localhost:8081/user';

  constructor(private http: HttpClient) {}
  saveUser(dtoRequest: MyUserDTORequest): Observable<MyUserDTOResponse> {
    return this.http.post<MyUserDTOResponse>(`${this.apiUrl}/save`, dtoRequest);
  }

  updateUser(dtoRequest: MyUserDTORequest): Observable<MyUserDTOResponse> {
    return this.http.put<MyUserDTOResponse>(`${this.apiUrl}/update`, dtoRequest);
  }

  deleteUserById(id: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/deleteId?id=${id}`);
  }

  deleteUserByEmail(email: string): Observable<any> {
    return this.http.delete(`${this.apiUrl}/deleteEmail?email=${email}`);
  }

  deleteUserByUsername(username: string): Observable<any> {
    return this.http.delete(`${this.apiUrl}/deleteUsername?username=${username}`);
  }

  findUserById(id: number): Observable<MyUserDTOResponse> {
    return this.http.get<MyUserDTOResponse>(`${this.apiUrl}/findId?id=${id}`);
  }

  findUserByEmail(email: string): Observable<MyUserDTOResponse> {
    return this.http.get<MyUserDTOResponse>(`${this.apiUrl}/findEmail?email=${email}`);
  }

  findUserByUsername(username: string): Observable<MyUserDTOResponse> {
    return this.http.get<MyUserDTOResponse>(`${this.apiUrl}/findUsername?username=${username}`);
  }

  findAllUsers(): Observable<MyUserDTOResponse[]> {
    return this.http.get<MyUserDTOResponse[]>(`${this.apiUrl}/find`);
  }

  checkUserPassword(email: string, password: string): Observable<any> {
    return this.http.get(`${this.apiUrl}/check?email=${email}&password=${password}`);
  }

  searchUserQuery(dtoRequest: MyUserDTORequest): Observable<MyUserDTOResponse[]> {
    return this.http.post<MyUserDTOResponse[]>(`${this.apiUrl}/search`, dtoRequest);
  }
}
