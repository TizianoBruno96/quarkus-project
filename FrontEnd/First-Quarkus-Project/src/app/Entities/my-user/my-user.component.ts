import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MyUserDTORequest } from '../dto_requests/my-user-dtorequest';

@Component({
  selector: 'app-my-user',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './my-user.component.html',
  styleUrls: ['./my-user.component.css']
})
export class MyUserComponent {
  @Input() myUser!: MyUserDTORequest;
}
