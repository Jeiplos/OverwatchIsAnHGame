package com.owh.service.impl;

import java.awt.image.BufferedImage;
import java.io.File;
import java.math.BigDecimal;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.opencv.opencv_java;

import com.owh.service.ImageMatcher;

public class ImageMatcherOpenCVImpl implements ImageMatcher {

    @Override
    public BigDecimal compare(File image1, File image2) {
        throw new UnsupportedOperationException("Unimplemented method 'compare'");
    }

    //使用OpenCV的模板匹配实现
    public BigDecimal compare(BufferedImage sourceImage, BufferedImage templateImage) {

        //javaCV本质是 Java 对 Cpp Opencv 的封装，底层是 native
        Loader.load(opencv_java.class);
        
        throw new UnsupportedOperationException("Unimplemented method 'compare'");
    }
    
    

    
}
