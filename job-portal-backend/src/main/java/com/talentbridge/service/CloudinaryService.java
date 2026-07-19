package com.talentbridge.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CloudinaryService {
    private final Cloudinary cloudinary;

    public CloudinaryService() {
        String cloudName = System.getenv("CLOUDINARY_CLOUD_NAME");
        String apiKey = System.getenv("CLOUDINARY_API_KEY");
        String apiSecret = System.getenv("CLOUDINARY_API_SECRET");
        if (cloudName == null || cloudName.isBlank() || apiKey == null || apiKey.isBlank() || apiSecret == null || apiSecret.isBlank()) {
            this.cloudinary = null;
            System.err.println("Cloudinary env vars not set — using mock upload behavior for development.");
        } else {
            this.cloudinary = new Cloudinary(ObjectUtils.asMap(
                    "cloud_name", cloudName,
                    "api_key", apiKey,
                    "api_secret", apiSecret
            ));
        }
    }

    public String uploadFile(byte[] bytes, String filename) throws Exception {
        if (this.cloudinary == null) {
            // development fallback: return a mock URL so flows can be tested without Cloudinary
            return "http://localhost:8080/mock-resumes/" + filename + ".pdf";
        }
        Map res = cloudinary.uploader().upload(bytes, ObjectUtils.asMap("resource_type", "auto", "public_id", filename));
        return res.get("secure_url").toString();
    }
}
