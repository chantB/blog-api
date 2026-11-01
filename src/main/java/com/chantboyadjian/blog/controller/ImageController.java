package com.chantboyadjian.blog.controller;

import com.chantboyadjian.blog.service.ImageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/images")
public class ImageController {

    private final ImageService imageService;

    public ImageController(ImageService imageService) {
        this.imageService = imageService;
    }

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<Map<String, String>> upload(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "folder", defaultValue = "content") String folder) {

        String key = imageService.upload(file, folder);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("key", key, "url", imageService.urlFor(key)));
    }
}