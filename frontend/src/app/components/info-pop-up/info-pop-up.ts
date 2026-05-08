import { Component, OnInit } from '@angular/core';
import { PopUpService } from "../../services/pop-up/pop-up";
import { Popup } from "../../models/pop-up/Popup.model";
import { NgClass, NgIf } from "@angular/common";

@Component({
  selector: 'app-popup',
  templateUrl: './info-pop-up.html',
  standalone: true,
  imports: [NgIf, NgClass],
  styleUrls: ['./info-pop-up.scss']
})
export class PopupComponent implements OnInit {

  popup: Popup | null = null;
  visible: boolean = false;

  constructor(private popupService: PopUpService) { }

  ngOnInit() {
    this.popupService.popup$.subscribe(val => {
      if (val != null) {
        this.popup = val;
        this.visible = true;

        setTimeout(() => {
          this.visible = false;
          this.popup = null;
        }, val.duration);
      }
    });
  }


  closePopup() {
    this.visible = false;
    this.popup = null;
  }

}
