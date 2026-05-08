import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import {DishTemplateDTO} from '../../models/templateDTO/dishTemplateDTO.model';
import {PopUpService} from '../pop-up/pop-up';
import { BehaviorSubject } from 'rxjs';
import {EMPTY_TEMPLATE} from '../../mocks/dishTemplateDTO.mock'


@Injectable({
  providedIn: 'root',
})
export class SuggestionService {

  public dishTemplate$: BehaviorSubject<DishTemplateDTO> = new BehaviorSubject<DishTemplateDTO>(EMPTY_TEMPLATE);

  constructor(private httpClient: HttpClient, private popupService: PopUpService) { }

  retrieveSuggestionFromPicture(picture_data: string){
    const body:any = {
      picture_data:picture_data
    }
    this.httpClient.post<DishTemplateDTO>("http://localhost:8080/suggestions/dishes/picture/", body, { headers: { 'Content-Type': 'application/json' } })
      .subscribe(this.handleDishTemplateResponse());
  }

  retrieveSuggestionFromName(user_input: string){
    this.httpClient.get<DishTemplateDTO>("http://localhost:8080/suggestions/dishes/"+user_input)
      .subscribe(this.handleDishTemplateResponse());
  }

  private handleDishTemplateResponse() {
    return {
      next: (data: DishTemplateDTO) => {
        const dishTemplateDTO: DishTemplateDTO = {
          name: data['name'],
          dishType: data['dishType'],
          dishSubType: data['dishSubType'],
          url: data['url'],
          dietInformation: data['dietInformation']
        };
        this.dishTemplate$.next(dishTemplateDTO);
      },
      error: (err: any) => {
        if (err.status === 500 || err.status === 404) {
          this.popupService.sendPopup({
            message: 'Erreur pendant la récupération du template',
            type: 'error',
            duration: 4000
          });
        }
      }
    };
  }

}
