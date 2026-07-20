package com.owh;

import java.awt.image.BufferedImage;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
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


    @Test
    public void testConverter() {

        BufferedImage bImage = this.screenshotService.screenshotAsBufferedImage();
        
        log.info("截图成功： " + bImage.toString());
        this.imageConverter.bufferedImateToMat(bImage);

    }
}
