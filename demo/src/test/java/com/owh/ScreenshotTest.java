package com.owh;

import com.owh.service.ScreenshotService;

import lombok.extern.slf4j.Slf4j;

import org.junit.jupiter.api.Test;
// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;

@Slf4j
@SpringBootTest
public class ScreenshotTest {
    static {
        System.setProperty(
            "java.awt.headless",
            "false"
        );
    }

    // private static final Logger log = LoggerFactory.getLogger(ScreenshotTest.class);

    @Autowired
    private ScreenshotService screenshotService;


    @Test
    public void testScreenshot() {

        File file = screenshotService.screenshot();

        log.info("截图保存位置: " + file.getAbsolutePath());
        System.out.println(
                "截图保存位置: " + file.getAbsolutePath()
        );

    }
}