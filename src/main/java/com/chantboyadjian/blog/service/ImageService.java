package com.chantboyadjian.blog.service;

import com.chantboyadjian.blog.storage.ImageStorage;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Service
public class ImageService {

    private static final Map<String, String> ALLOWED_TYPES = Map.of(
            "image/jpeg", "jpg",
            "image/png", "png",
            "image/webp", "webp",
            "image/gif", "gif");
    private static final Set<String> FOLDERS = Set.of("covers", "content");

    private final ImageStorage storage;

    public ImageService(ImageStorage storage) {
        this.storage = storage;
    }

    /** Stores the image and returns its key, e.g. "covers/3f9a....jpg". */
    public String upload(MultipartFile file, String folder) {
        if (!FOLDERS.contains(folder)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unknown folder");
        }
        String extension = ALLOWED_TYPES.get(file.getContentType());
        if (extension == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Only JPEG, PNG, WebP and GIF images are allowed");
        }

        String key = folder + "/" + UUID.randomUUID() + "." + extension;
        try (InputStream in = file.getInputStream()) {
            storage.save(key, in, file.getSize(), file.getContentType());
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Could not read the uploaded file", e);
        }
        return key;
    }

    public String urlFor(String key) {
        return storage.urlFor(key);
    }
}
