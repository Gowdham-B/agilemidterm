package com.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    public void testCalculateDiscountValid() {
        App obj = new App();
        assertEquals(135.0, obj.calculateDiscount(150.0), 0.001);
    }

    @Test
    public void testCalculateDiscountInvalid() {
        App obj = new App();
        assertEquals(50.0, obj.calculateDiscount(50.0), 0.001);
    }

}