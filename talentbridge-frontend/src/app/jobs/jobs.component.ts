import { Component, OnInit } from "@angular/core";
import { JobService } from "./job.service";
import { ApplicationService } from "../applications/application.service";

@Component({
  selector: "app-jobs",
  template: `
    <div class="container mt-4">
      <h3>Jobs</h3>
      <div *ngIf="jobs?.length; else empty">
        <div *ngFor="let j of jobs" class="card mb-2">
          <div class="card-body">
            <h5 class="card-title">{{ j.title }}</h5>
            <p class="card-text">{{ j.description }}</p>
            <div class="mt-2">
              <input type="file" (change)="onFile($event, j.id)" />
              <button class="btn btn-sm btn-success ms-2" (click)="apply(j.id)">
                Apply
              </button>
            </div>
          </div>
        </div>
      </div>
      <ng-template #empty><p>No jobs found.</p></ng-template>
    </div>
  `,
})
export class JobsComponent implements OnInit {
  jobs: any[] = [];
  private selectedFile: File | null = null;
  constructor(
    private jobService: JobService,
    private appService: ApplicationService,
  ) {}
  ngOnInit() {
    this.jobService.list().subscribe((j) => (this.jobs = j));
  }

  onFile(event: any, jobId: number) {
    const f: File = event.target.files[0];
    if (f) this.selectedFile = f;
  }

  apply(jobId: number) {
    if (!this.selectedFile) {
      alert("Select a resume file first");
      return;
    }
    // for demo use userId=1
    this.appService
      .apply(jobId, 1, this.selectedFile)
      .subscribe({
        next: (res: any) => alert("Applied"),
        error: (e) => alert("Apply failed"),
      });
  }
}
