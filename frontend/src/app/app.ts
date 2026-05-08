import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import {PopupComponent} from './components/info-pop-up/info-pop-up';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, PopupComponent],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {
  protected readonly title = signal('frontend');
}
