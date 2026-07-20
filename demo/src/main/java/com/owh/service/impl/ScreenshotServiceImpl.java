package com.owh.service.impl;

import com.owh.service.ScreenshotService;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

@Service
public class ScreenshotServiceImpl implements ScreenshotService {

    private final Robot robot;
    private final GraphicsDevice screen;

    public ScreenshotServiceImpl(
            Robot robot,
            GraphicsDevice screen) {

        this.robot = robot;
        this.screen = screen;
    }

    @Override
    public File screenshot() {
        
        BufferedImage image = this.screenshotAsBufferedImage();
        File file = new File("ScreenShot.png");

        try {
            ImageIO.write(
                image,
                "png",
                file
            );

            return file;
        } catch (Exception e){
            throw new RuntimeException(e);
        }
        // return null;
    }

    public BufferedImage screenshotAsBufferedImage() {
        Rectangle rectangle = screen.getDefaultConfiguration().getBounds();
        BufferedImage image = robot.createScreenCapture(rectangle);
        return image;
    }

}
