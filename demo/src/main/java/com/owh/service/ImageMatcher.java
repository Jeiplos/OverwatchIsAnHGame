package com.owh.service;

import java.io.File;
import java.math.BigDecimal;

public interface ImageMatcher {

    
    public BigDecimal compare(File image1, File image2);

}
