package com.owh.config;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.bytedeco.opencv.opencv_core.Rect;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import java.awt.*;
import java.lang.reflect.Array;

@Slf4j
@Configuration
public class ScreenConfig {

    public static final List<Integer> LOCATION_Y_HEROES_SNAPSHOTS = List.of(
            377, 509, 641, 773, 905,
            1189, 1321, 1453, 1585, 1717);
    public static final Integer LOCATION_X_HEROES_SNAPSHOTS = 692;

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

        log.info("目标显示器已选中: " + target.getIDstring() + " 高度: " + dm.getHeight() + "px" + "刷新率: " + dm.getRefreshRate()
                + " Hz");

        return target;
    }

    @Bean
    // @Qualifier("SnapZones")
    // 框架里只有一种这个类型的Bean时不用带别名
    public List<Rect> snapZones(GraphicsDevice screen) {

        DisplayMode dm = screen.getDisplayMode();

        if (dm.getHeight() == EEnum.FOURK.code) {

            return ScreenConfig.LOCATION_Y_HEROES_SNAPSHOTS.stream()
                    .map(y -> new Rect(LOCATION_X_HEROES_SNAPSHOTS, y, EEnum.SNAPLONG.code, EEnum.SNAPLONG.code))
                    .collect(Collectors.toList());
            // return List.of(
            //         new Rect(692, 377, EEnum.SNAPLONG.code, EEnum.SNAPLONG.code),
            //         new Rect(692, 509, EEnum.SNAPLONG.code, EEnum.SNAPLONG.code),
            //         new Rect(692, 641, EEnum.SNAPLONG.code, EEnum.SNAPLONG.code),
            //         new Rect(692, 773, EEnum.SNAPLONG.code, EEnum.SNAPLONG.code),
            //         new Rect(692, 905, EEnum.SNAPLONG.code, EEnum.SNAPLONG.code),
            //         new Rect(692, 1189, EEnum.SNAPLONG.code, EEnum.SNAPLONG.code),
            //         new Rect(692, 1321, EEnum.SNAPLONG.code, EEnum.SNAPLONG.code),
            //         new Rect(692, 1453, EEnum.SNAPLONG.code, EEnum.SNAPLONG.code),
            //         new Rect(692, 1585, EEnum.SNAPLONG.code, EEnum.SNAPLONG.code),
            //         new Rect(692, 1717, EEnum.SNAPLONG.code, EEnum.SNAPLONG.code));
        }
        return List.of();

    }

    public enum EEnum {
        FOURK(2160),
        SNAPLONG(128);

        private final int code;

        EEnum(int code) {
            this.code = code;
        }

        public int getCode() {
            return code;
        }
    }

}
