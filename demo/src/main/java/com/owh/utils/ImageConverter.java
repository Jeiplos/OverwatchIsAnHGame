package com.owh.utils;

import static org.bytedeco.opencv.global.opencv_imgproc.*;

import java.awt.image.BufferedImage;

import org.bytedeco.javacv.Frame;
import org.bytedeco.javacv.Java2DFrameConverter;
import org.bytedeco.javacv.OpenCVFrameConverter;
import org.bytedeco.javacv.OpenCVFrameConverter.ToMat;
import org.bytedeco.opencv.opencv_core.Mat;
import org.bytedeco.opencv.opencv_core.Rect;
import org.springframework.stereotype.Component;
// import org.bytedeco.opencv.opencv_core.Mat;
// import org.springframework.stereotype.Service;
// import static org.bytedeco.opencv.global.opencv_core.DEPTH_UBYTE;

@Component
//用于 Java 图像和 Opencv 图像格式的转换
public class ImageConverter {
    
    private final Java2DFrameConverter converter;
    private final OpenCVFrameConverter.ToMat toMatConverter;

    //框架注入
    public ImageConverter(Java2DFrameConverter converter, ToMat toMatConverter) {
        this.converter = converter;
        this.toMatConverter = toMatConverter;
    }

    public Mat bufferedImateToMat(BufferedImage image) {

        //用 javaCV 转换成 Frame
        Frame frame = converter.convert(image);
        //opencv 从 frame 转换到 mat
        return toMatConverter.convert(frame);
    }

    public Mat cvtToGray(Mat imgMat) {

        Mat grayMat = new Mat();
        cvtColor(imgMat, grayMat, COLOR_BGR2GRAY);
        return grayMat;
    }

    public Mat roiMat(Mat fullMat, Rect rect) {

        return new Mat(
            fullMat,
            rect
        );

    }
}
