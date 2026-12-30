package com.cinebook.controller;

import java.io.IOException;
import java.util.Map;

import com.cinebook.service.CloudinaryService;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/admin/media")
public class MediaController {

    private final CloudinaryService cloudinaryService;

    public MediaController(CloudinaryService cloudinaryService) {
        this.cloudinaryService = cloudinaryService;
    }

    @PostMapping(
            value = "/banner",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<?> uploadBanner(
            @RequestParam("file") MultipartFile file) {

        try {
            Map<?, ?> result = cloudinaryService.uploadBanner(file);

            return ResponseEntity.ok(
                    new BannerUploadResponse(
                            result.get("secure_url").toString(),
                            result.get("public_id").toString()
                    )
            );

        } catch (IllegalArgumentException exception) {

            return ResponseEntity.badRequest().body(
                    Map.of("message", exception.getMessage())
            );

        } catch (IOException exception) {

            return ResponseEntity.internalServerError().body(
                    Map.of("message", "Unable to upload banner image.")
            );
        }
    }

    public record BannerUploadResponse(
            String url,
            String publicId
    ) {}
}