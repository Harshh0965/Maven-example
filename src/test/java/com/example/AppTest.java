package com.example;

import org.junit.Assert;
import org.junit.Test;

public class AppTest {

    @Test
    public void testSum() {

        int result = App.sum(5, 10);

        System.out.println("Running test: 5 + 10 = " + result);

        Assert.assertEquals(15, result);
    }
}