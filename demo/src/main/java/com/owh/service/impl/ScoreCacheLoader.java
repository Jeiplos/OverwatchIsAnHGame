package com.owh.service.impl;

import java.io.IOException;

import com.owh.service.CacheLoader;

public class ScoreCacheLoader implements CacheLoader {

    public final String cacheName = "HeroScores";

    @Override
    public void loadCache() throws IOException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'loadCache'");
    }

    @Override
    public String getCacheName() {
        return cacheName;
    }
    
    

}
