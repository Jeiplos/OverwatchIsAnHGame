package com.owh.service.impl;


import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.owh.service.CacheLoader;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
@Slf4j
@Component
public class CacheFactory {
    
    private final Map<String, CacheLoader> cacheLoaders;

    CacheFactory(List<CacheLoader> cacheLoaderList) {
        cacheLoaders = new HashMap<>();
        cacheLoaderList.forEach(c -> {
            this.cacheLoaders.put(c.getCacheName(), c);
        });
    }

    @PostConstruct
    public void init() {

        for(CacheLoader loader: cacheLoaders.values()) {

                try {
                    loader.loadCache();
                } catch (IOException e) {
                    
                    log.error(e.getMessage());
                }
        }
    }

    public Optional<CacheLoader> getByName(String name) {

        return Optional.ofNullable(this.cacheLoaders.get(name));
    }
     

}
