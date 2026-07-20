package com.owh.config;

import org.bytedeco.javacv.Java2DFrameConverter;
import org.bytedeco.javacv.OpenCVFrameConverter;
import org.bytedeco.javacv.OpenCVFrameConverter.ToMat;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.awt.*;

@Configuration
public class AppConfig {

    private static final Logger log = LoggerFactory.getLogger(AppConfig.class);

    @Value("${screen.index:0}")
    private int screenIndex;

    @Bean
    public GraphicsDevice targetScreen() {

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice[] screens = ge.getScreenDevices();

        log.info("检测到 {} 个显示器", screens.length);

        if (screens.length == 0) {
            log.error("未检测到任何显示器");
            throw new RuntimeException("未检测到任何显示器");
        }
        if (screenIndex >= screens.length) {

            log.error("显示器索引 " + screenIndex + " 超出范围，共 " + screens.length + " 个显示器");

            throw new RuntimeException("显示器索引 " + screenIndex + " 超出范围，共 " + screens.length + " 个显示器");
        }

        GraphicsDevice target = screens[screenIndex];
        DisplayMode dm = target.getDisplayMode();
        
        // System.out.println("高度: " + dm.getHeight() + " px");
        // System.out.println("刷新率: " + dm.getRefreshRate() + " Hz");

        log.info("目标显示器已选中: " + target.getIDstring() + " 高度: " + dm.getHeight() + "px" + "刷新率: " + dm.getRefreshRate() + " Hz");

        return target;
    }

    @Bean
    public Robot robot() throws AWTException {

        log.info("===== Robot 正在创建 =====");
        return new Robot();
    }


    @Bean
    public Java2DFrameConverter java2DFrameConverter() {

        return new Java2DFrameConverter();

    }

    @Bean
    public ToMat frameToMatConverter() {
        return new ToMat();
    } 
}