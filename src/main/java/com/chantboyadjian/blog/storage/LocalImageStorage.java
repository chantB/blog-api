package com.chantboyadjian.blog.storage;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

@Component
public class LocalImageStorage implements ImageStorage {

    private final Path root;
    private final String baseUrl;

    public LocalImageStorage(ImageProperties props) {
        this.root = Path.of(props.directory()).toAbsolutePath().normalize();
        this.baseUrl = props.baseUrl();
    }

    @Override
    public void save(String key, InputStream content, long size, String contentType) {
        Path target = resolve(key);
        try {
            Files.createDirectories(target.getParent());
            Files.copy(content, target, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Could not store the image", e);
        }
    }

    @Override
    public void delete(String key) {
        try {
            Files.deleteIfExists(resolve(key));
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Could not delete the image", e);
        }
    }

    @Override
    public String urlFor(String key) {
        return (key == null || key.isBlank()) ? null : baseUrl + "/" + key;
    }

    private Path resolve(String key) {
        Path path = root.resolve(key).normalize();
        if (!path.startsWith(root)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid image key");
        }
        return path;
    }
}
