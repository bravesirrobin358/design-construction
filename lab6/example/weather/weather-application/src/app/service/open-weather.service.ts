import { inject, Injectable } from '@angular/core';
import {
  HttpClient,
  HttpErrorResponse,
  HttpParams,
} from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';

const baseUrl = 'http://api.openweathermap.org/data/2.5/';
const APPID_HEADER = 'cb21cefd65395bef37238c7129458a67';
const resource = 'weather';

@Injectable({
  providedIn: 'root',
})
export class OpenWeatherService {
  private httpClient: HttpClient = inject(HttpClient);

  public getWeatherAtCity(city: string, country: string): Observable<unknown> {
    const params = new HttpParams()
      .set('q', city + ',' + country)
      .set('appid', APPID_HEADER);
    const options = { params, responseType: 'json' as const };
    return this.httpClient
      .get(baseUrl + resource, options)
      .pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    return throwError(
      () => 'Error - Unable to retrieve Weather Condition for Specified City.'
    );
  }
}
