package com.owh.service.impl;

import org.springframework.stereotype.Service;

// import java.awt.image.BufferedImage;
// import java.io.File;
@Service
public class Main {
    
    private final ScreenshotServiceImpl screenshotService;


    public Main(ScreenshotServiceImpl screenshotServiceImpl) {

        this.screenshotService = screenshotServiceImpl;

    }

    //主流程
    public void process() {

        //截图
        // BufferedImage bImage = this.screenshotService.screenshotAsBufferedImage();
        this.screenshotService.screenshot();
        //切出指定区域按脚标0-9区分


    }

}
