package com.demo.service.impl;
import com.demo.annotation.TrackTime;
import com.demo.exception.ProductNotFoundException;
import com.demo.service.ProductService;
import org.springframework.stereotype.Service;
@Service
public class ProductServiceImpl implements ProductService {
    // AOP will automatically measure the time for this function.
    @TrackTime
    @Override
    public String getProduct(String id) throws InterruptedException {
        // The simulation of a heavy task takes
        // 1 second (1000 milliseconds) to process.
        Thread.sleep(1000);
        if ("123".equals(id)) {
            return "Product iPhone 15";
        }
        // Just need to throw, GlobalExceptionHandler will take care the rest themselves
        throw new ProductNotFoundException("Product id " + id + " does not exist");
    }
}