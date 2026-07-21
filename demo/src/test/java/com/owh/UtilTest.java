package com.owh;

import java.awt.image.BufferedImage;
import java.util.List;

import org.bytedeco.opencv.opencv_core.Rect;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;

import com.owh.service.impl.ScreenshotServiceImpl;
import com.owh.utils.ImageConverter;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class UtilTest {
        static {
        System.setProperty(
            "java.awt.headless",
            "false"
        );
    }
    @Autowired
    private ImageConverter imageConverter;
    @Autowired
    private ScreenshotServiceImpl screenshotService;
    @Autowired
    private List<Rect> snapZones;

    @Test
    public void testConverter() {

        BufferedImage bImage = this.screenshotService.screenshotAsBufferedImage();
        
        log.info("截图成功： " + bImage.toString());
        this.imageConverter.bufferedImateToMat(bImage);

    }

    @Test
    public void testSnapZones() {

        List<Rect> lr = this.snapZones;

        log.info("获取Tab头像列表如下： " + lr.size());
    }
}
