package com.chantboyadjian.blog.storage;

import java.io.InputStream;

public interface ImageStorage {

    void save(String key, InputStream content, long size, String contentType);

    void delete(String key);

    /** Public URL (or path) the browser uses to load the image. */
    String urlFor(String key);
}
