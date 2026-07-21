package com.owh.service.impl;

import java.awt.image.BufferedImage;
import java.io.File;
import java.math.BigDecimal;

import org.bytedeco.javacpp.DoublePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.indexer.DoubleIndexer;
import org.bytedeco.opencv.opencv_java;
import org.bytedeco.opencv.opencv_core.Mat;

// import static org.bytedeco.opencv.global.opencv_core.minMaxLoc;
import static org.bytedeco.opencv.global.opencv_imgproc.*;
import com.owh.service.ImageMatcher;

public class ImageMatcherOpenCVImpl implements ImageMatcher {

    @Override
    public BigDecimal compare(File image1, File image2) {
        throw new UnsupportedOperationException("Unimplemented method 'compare'");
    }

    // 使用OpenCV的模板匹配实现
    public BigDecimal compare(BufferedImage sourceImage, BufferedImage templateImage) {

        // javaCV本质是 Java 对 Cpp Opencv 的封装，底层是 native
        Loader.load(opencv_java.class);

        throw new UnsupportedOperationException("Unimplemented method 'compare'");
    }

    public double compare(Mat source, Mat template) {

        // 转换成灰度
        Mat sourceGray = new Mat();
        Mat templateGray = new Mat();

        cvtColor(source, sourceGray, COLOR_BGR2GRAY);
        cvtColor(template, templateGray, COLOR_BGR2GRAY);

        Mat result = new Mat();
        matchTemplate(sourceGray, templateGray, result, TM_CCOEFF_NORMED);

        // 获取最大匹配值
        // DoublePointer minVal = new DoublePointer(1);
        // DoublePointer maxVal = new DoublePointer(1);

        // minMaxLoc(
        // result,
        // minVal,
        // maxVal,
        // null,
        // null,
        // null
        // );

        // return maxVal.get();

        try (DoubleIndexer indexer = result.createIndexer()) {
            return indexer.get(0, 0);
        }
    }

}
