import { Injectable } from "@angular/core";
import { HttpClient } from "@angular/common/http";
import { environment } from "../../environments/environment";

@Injectable({ providedIn: "root" })
export class ApplicationService {
  constructor(private http: HttpClient) {}

  apply(jobId: number, userId: number, file: File) {
    const fd = new FormData();
    fd.append("jobId", String(jobId));
    fd.append("userId", String(userId));
    fd.append("resume", file, file.name);
    return this.http.post(`${environment.apiUrl}/application/apply`, fd);
  }
}
