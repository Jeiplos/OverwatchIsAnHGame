package com.owh.service.impl;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.imageio.ImageIO;

import org.bytedeco.opencv.opencv_core.Mat;
import org.bytedeco.opencv.opencv_core.Rect;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.owh.config.ScreenConfig;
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
            ImageConverter imageConverter) {

        this.screenshotService = screenshotServiceImpl;
        this.rectList = rectList;
        this.imageConverter = imageConverter;
    }

    // 主流程
    public void process() {

        if (rectList.size() == 0) {
            log.warn("当前显示器分辨率不支持");
            return;
        }

        // 截图
        BufferedImage bImage = this.screenshotService.screenshotAsBufferedImage();

        // 获取战绩页头像，1-4为队友，5-9为对方
        // List<Mat> matList = sss(bImage, this.rectList);
        List<Mat> matList = this.rectList.stream()
                .map(re -> this.imageConverter.roiMat(this.imageConverter.bufferedImateToMat(bImage), re))
                .collect(Collectors.toList());

        // 假设存在一个MatList是英雄头像缓存
        List<Mat> lm = List.of();

    }

    // 准备头像
    public void prepareHeroes() {

        List<BufferedImage> fileList = this.loadImagesByPrefix();
        List<BufferedImage> snapImages = this.getSubImages(fileList);

        Path outputDir = Paths.get(this.dir + "/output");
        if (!Files.exists(outputDir)) {
            try {
                Files.createDirectories(outputDir);
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }

        for (int i = 0; i < snapImages.size(); i++) {

            BufferedImage image = snapImages.get(i);

            if (image == null) 
                continue;

            String fileName = String.format("%s_%d" + ".png", "hero", i+1);
            Path outputPath = outputDir.resolve(fileName);

            try {

                ImageIO.write(image, "png", outputPath.toFile());

            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

            log.info("输出了文件: " + outputPath.toString());
        }

    }

    private List<BufferedImage> loadImagesByPrefix() {
        Path dirPath = Paths.get(this.dir);

        if (!Files.exists(dirPath) || !Files.isDirectory(dirPath)) {
            log.error("");
            return new ArrayList<>();
        }

        try (Stream<Path> paths = Files.list(dirPath)) {
            return paths.filter(Files::isRegularFile)
                    .filter(path -> {
                        String fileName = path.getFileName().toString();
                        return fileName.startsWith(this.prefix);
                    })
                    .map(v -> {
                        try {
                            return ImageIO.read(v.toFile());
                        } catch (IOException e) {
                            log.error("loadImagesByPrefix() stream 处理出错");
                        }
                        return null;
                    })
                    .collect(Collectors.toList());

        } catch (IOException e) {
            log.error(e.toString());
            return new ArrayList<>();
        }
    }

    private List<BufferedImage> getSubImages(List<BufferedImage> images) {

            return images.stream()
                    .filter(v -> v != null)
                    .flatMap(image -> {
                        return ScreenConfig.LOCATION_Y_HEROES_SNAPSHOTS.stream()
                                .map(y -> image.getSubimage(ScreenConfig.LOCATION_X_HEROES_SNAPSHOTS, y, 128, 128)); //在没有威能时窗口会小100px...
                    })
                    .collect(Collectors.toList());

    }


}
