package com.cinebook.service;

import java.io.IOException;
import java.util.Map;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class CloudinaryService {

    private final Cloudinary cloudinary;

    public CloudinaryService(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    public Map<?, ?> uploadBanner(MultipartFile file) throws IOException {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Please select an image.");
        }

        if (file.getSize() > 10 * 1024 * 1024) {
            throw new IllegalArgumentException(
                    "Image size must not exceed 10 MB."
            );
        }

        String contentType = file.getContentType();

        if (contentType == null ||
                !ListOfAllowedTypes.contains(contentType)) {
            throw new IllegalArgumentException(
                    "Only JPEG, PNG and WebP images are allowed."
            );
        }

        return cloudinary.uploader().upload(
                file.getBytes(),
                ObjectUtils.asMap(
                        "folder", "cinebook/banners",
                        "resource_type", "image"
                )
        );
    }

    private static final java.util.Set<String> ListOfAllowedTypes =
            java.util.Set.of(
                    "image/jpeg",
                    "image/png",
                    "image/webp"
            );
}