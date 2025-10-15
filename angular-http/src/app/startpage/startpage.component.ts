import { Component } from '@angular/core';

@Component({
  selector: 'app-startpage',
  standalone: false,
  templateUrl: './startpage.component.html',
  styleUrls: ['./startpage.component.css']
})
export class StartpageComponent {
  activeIndex = 0; // Starts with first button

  constructor() {
    // every 0.5 sec an arrow is blus
    setInterval(() => {
      this.activeIndex = (this.activeIndex + 1) % 6; // 6 Buttons
    }, 500);
}
}
