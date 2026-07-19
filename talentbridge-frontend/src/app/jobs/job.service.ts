import { Injectable } from "@angular/core";
import { HttpClient } from "@angular/common/http";
import { environment } from "../../environments/environment";

@Injectable({ providedIn: "root" })
export class JobService {
  constructor(private http: HttpClient) {}

  list() {
    return this.http.get<any[]>(`${environment.apiUrl}/jobs`);
  }

  get(id: any) {
    return this.http.get(`${environment.apiUrl}/jobs/${id}`);
  }

  create(payload: any) {
    return this.http.post(`${environment.apiUrl}/jobs`, payload);
  }
}
