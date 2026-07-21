package com.owh;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.owh.service.impl.Main;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class ServiceTest {
    
    @Autowired
    private Main s;
    static {
        System.setProperty(
            "java.awt.headless",
            "false"
        );
    }
    @Test
    public void testProcess() {
        this.s.process();
    }

    @Test
    public void testPrepareHeroes() {

        this.s.prepareHeroes();
    }
}
