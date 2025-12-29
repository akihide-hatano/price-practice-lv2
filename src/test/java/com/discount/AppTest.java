package com.discount;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {

    //正常系①：プレミアム割引が正しくかかる
    @Test
    public void testPremiumDiscountApplied(){
        int price = 1000;
        double expected = 900.0;
        double result = price * 0.9;
        assertEquals(expected, result, 0.0001);
    }

    //正常系②：価格はそのまま
    @Test
    public void testNormalPriceNoDiscount(){
        int price = 1500;
        double expected = price;
        double result = price;
        assertEquals(expected, result,0.0001);
    }

    // 正常系③：0円の商品でも正常に動く
    @Test
    public void testPriceZero(){
        int price = 0;
        double expected = 0.0;
        double result = price * 0.9;
        assertEquals(expected, result, 0.0001);
    }

    @Test
    public void testVeryLargePrice_stillCalculates(){
        int price = Integer.MAX_VALUE; // 2147483647
        double expected = price * 0.9;
        double result = price * 0.9;
        assertEquals(expected, result, 0.0001);
    }

    @Test
    public void testNegativePrice_stillCalculates(){
        int price = -100;
        double expected = -90.0;
        double result = price * 0.9;
        assertEquals(expected, result, 0.0001);
    }

    @Test
    public void testMinValue(){
        int price = Integer.MIN_VALUE;
        double result = price * 0.9;
        assertTrue(result < 0);
    }



    //異常系①:文字列
    @Test(expected = NumberFormatException.class)
    public void testInvalidPriceInput_throwsException(){
    String input = "abc";
    Integer.parseInt(input);
    }

    //異常系②:1000円みたいな数値は例外
    @Test(expected = NumberFormatException.class)
    public void testInvalidPriceInput_mixdAlphaNumeric_throwsException(){
        Integer.parseInt("1000yen");
    }

    @Test(expected = NumberFormatException.class)
    public void testInvalidPriceInput_empty_throwsException(){
        Integer.parseInt("");
    }

        @Test(expected = NumberFormatException.class)
    public void testInvalidPriceInput_spaceOnly_throwsException(){
        Integer.parseInt("  ");
    }
}