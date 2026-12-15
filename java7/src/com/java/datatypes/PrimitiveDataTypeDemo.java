package com.java.datatypes;

import java.util.Scanner;

public class PrimitiveDataTypeDemo {
    public static void main(String args[])
    {
        System.out.println("All primitive DataType");

        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter Age:");
        byte age = scanner.nextByte();

        System.out.println("Enter Year:");
        short year = scanner.nextShort();

        System.out.println("Enter Salary:");
        int salary = scanner.nextInt();

        System.out.println("Enter Mobile Number:");
        long mobileNumber = scanner.nextShort();

        System.out.println("Enter Tempereture:");
        float temperature=scanner.nextFloat();

        System.out.println("Enter product Price:");
        double price = scanner.nextDouble();

        System.out.println("Enter Grade:");
        char grade = scanner.next().charAt(0);

        System.out.println("IsActive");
        boolean isActive = scanner.nextBoolean();

        scanner.close();


    }
}
