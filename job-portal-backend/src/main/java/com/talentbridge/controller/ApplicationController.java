package com.talentbridge.controller;

import com.talentbridge.entity.ApplicationEntity;
import com.talentbridge.repository.ApplicationRepository;
import com.talentbridge.service.CloudinaryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/application")
public class ApplicationController {

    private final ApplicationRepository applicationRepository;
    private final CloudinaryService cloudinaryService;

    public ApplicationController(ApplicationRepository applicationRepository, CloudinaryService cloudinaryService) {
        this.applicationRepository = applicationRepository;
        this.cloudinaryService = cloudinaryService;
    }

    @PostMapping(path = "/apply", consumes = {"multipart/form-data"})
    public ResponseEntity<?> apply(@RequestParam Long jobId, @RequestParam Long userId, @RequestPart MultipartFile resume) throws Exception {
        String filename = "resume_" + System.currentTimeMillis();
        String url = cloudinaryService.uploadFile(resume.getBytes(), filename);
        ApplicationEntity app = new ApplicationEntity();
        app.setJobId(jobId);
        app.setUserId(userId);
        app.setResumeUrl(url);
        app.setStatus("APPLIED");
        applicationRepository.save(app);
        return ResponseEntity.ok(Map.of("message", "applied", "resumeUrl", url));
    }
}
