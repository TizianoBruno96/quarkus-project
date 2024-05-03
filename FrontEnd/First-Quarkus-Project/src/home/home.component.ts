import {Component, OnInit} from '@angular/core';
import {CommonModule} from '@angular/common';
import { MyUserComponent } from '../app/Entities/my-user/my-user.component';
import { MyUserDTOResponse } from '../app/Entities/dto_responses/my-user-dtoresponse';
import { UserService } from '../app/service/user.service';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, MyUserComponent],
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css'],
})
export class HomeComponent implements OnInit {
  readonly baseUrl = 'https://angular.dev/assets/tutorials/common';

  users: MyUserDTOResponse[] = [];

  constructor(private userService: UserService) {}

  ngOnInit() {
    this.userService.findAllUsers().subscribe(data => {
      this.users = data;
    }, error => {
      console.error('Errore durante il recupero degli utenti:', error);
    });
    
  }
}