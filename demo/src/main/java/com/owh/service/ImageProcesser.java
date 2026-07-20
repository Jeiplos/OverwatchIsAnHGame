package com.owh.service;

import java.awt.image.BufferedImage;

import org.bytedeco.opencv.opencv_core.Mat;

public interface ImageProcesser {
    
    public Mat[] divideImage (BufferedImage image);
}
