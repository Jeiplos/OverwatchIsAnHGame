package com.owh.service.impl;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import org.bytedeco.opencv.opencv_core.Mat;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.stereotype.Component;

import com.owh.service.CacheLoader;
import com.owh.utils.ImageConverter;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class ImageCacheLoader implements CacheLoader {
    
    // private final Map<String, Mat> imageCache = new ConcurrentHashMap<>(); 
    
    private final ArrayList<HeroImages> imageCache = new ArrayList<>(50);

    private final ImageConverter imageConverter;

    public final String cacheName = "Heroes";

    public ImageCacheLoader(ImageConverter imageConverter) {
        this.imageConverter = imageConverter;
    }

    @Override
    public void loadCache() throws IOException {

        String pattern = "classpath*:heroes/*.png";

        ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] resources = resolver.getResources(pattern);

        if (resources.length == 0) {
            
            log.warn("💅未加载到任何缩略图！");
            return;
        }

        for (Resource resource: resources) {

            String filename = resource.getFilename();

            String key = filename.substring(0, filename.lastIndexOf('.'));

            try {
                byte[] bytes = resource.getInputStream().readAllBytes();

                try (ByteArrayInputStream bais = new ByteArrayInputStream(bytes)) {

                    BufferedImage image = ImageIO.read(bais);

                    if (image != null) {

                        imageCache.add(new HeroImages(key, this.imageConverter.cvtToGray(this.imageConverter.bufferedImateToMat(image))));

                        log.info("加载成功: " + filename);
                    }

                }
            } catch (Exception e) {
                log.error("加载失败: " + filename);
            }

        }


    }


    @Override
    public String getCacheName() {
        return this.cacheName;
    }

    /**
     *  HeroImages
     */
    public record HeroImages(String name, Mat grayImage) {}

}
