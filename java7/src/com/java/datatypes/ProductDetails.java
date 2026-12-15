package com.java.datatypes;

import java.util.Scanner;

public class ProductDetails {

    public static void main(String[] args)
    {

        System.out.println("Product Details:");

        System.out.println("Enter Product ID:");
        Scanner scanner=new Scanner(System.in);
        int productID = scanner.nextInt();

        System.out.println("Product Catetogory Code:");
        scanner.next().charAt(0);

        System.out.println("Enter Product Quantity:");
        short quantity = scanner.nextShort();

        System.out.println("Enter Unite price:");
        double price = scanner.nextDouble();

        System.out.println("Enter Discount Percentage:");
        float discount = scanner.nextFloat();

        System.out.println("Enter suplier mobile Number:");
        long contact = scanner.nextLong();

        System.out.println("Is Product Available:");
        boolean available = scanner.nextBoolean();

        System.out.println("Enter Product Rating:");
        //105970648
        char rating = scanner.next().charAt(0);

        scanner.close();




    }
}
