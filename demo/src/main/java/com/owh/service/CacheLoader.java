package com.owh.service;

import java.io.IOException;

public interface CacheLoader {
    
    void loadCache() throws IOException;

    String getCacheName();

}
