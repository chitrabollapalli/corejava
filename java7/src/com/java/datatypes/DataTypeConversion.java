package com.java.datatypes;

public class DataTypeConversion
{
    public static void main(String[] args)
    {
        double price = 10000;
        int discountPercentage = 15;

       double discountAmount = price*discountPercentage/100;
       double finalPrice = price-discountAmount;

        System.out.println("Price Details:" +finalPrice);

    }
}
