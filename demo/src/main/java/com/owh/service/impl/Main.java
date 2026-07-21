package com.owh.service.impl;

import java.awt.image.BufferedImage;
import java.util.List;
import java.util.stream.Collectors;

import org.bytedeco.opencv.opencv_core.Mat;
import org.bytedeco.opencv.opencv_core.Rect;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.owh.utils.ImageConverter;

import lombok.extern.slf4j.Slf4j;

// import java.io.File;
@Service
@Slf4j
public class Main {

    @Value("${screenshots.dir}")
    private String dir;
    @Value("${screenshots.prefix}")
    private String prefix;

    private final ScreenshotServiceImpl screenshotService;
    private final List<Rect> rectList;
    private final ImageConverter imageConverter;

    public Main(
        ScreenshotServiceImpl screenshotServiceImpl,
        List<Rect> rectList,
        ImageConverter imageConverter
    ) {

        this.screenshotService = screenshotServiceImpl;
        this.rectList = rectList;
        this.imageConverter = imageConverter;
    }

    //主流程
    public void process() {
        
        if (rectList.size() == 0) {
            log.warn("当前显示器分辨率不支持");
            return;
        }

        //截图
        BufferedImage bImage = this.screenshotService.screenshotAsBufferedImage();

        //获取战绩页头像，1-4为队友，5-9为对方
        // List<Mat> matList = sss(bImage, this.rectList); 
        List<Mat> matList = this.rectList.stream()
            .map(re -> this.imageConverter.roiMat(this.imageConverter.bufferedImateToMat(bImage), re))
            .collect(Collectors.toList());
        
        //假设存在一个MatList是英雄头像缓存
        List<Mat> lm = List.of();

        


    }

    //准备头像
    public void prepareHeroes() {


        
    }


}
