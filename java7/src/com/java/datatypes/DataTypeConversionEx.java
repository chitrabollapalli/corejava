package com.java.datatypes;

public class DataTypeConversionEx {
    public  static void main(String[] args)
    {

        //Student marks Scenario
        //(Decimal lost before assignment)

        int m1=80;
        int m2=89;
        int m3=90;

        double averageMarks = (m1+m2+m3)/3;
      //  System.out.println("Student Average Marks:"  +averageMarks);//86.0 Its Wrong

        //Implicit Conversion

        double average = (double) (m1+m2+m3)/3.0;
        System.out.println("Student Average Marks:"  +average);

        //Age Enterd Decimal
        double age = 28.9;
        int intage = (int)age;
        System.out.println("age is:"  +intage);

        double percentage = 78.9;
        int gradeScore = (int) percentage;
        System.out.println("student Grade:"  +percentage);


        int a=10;
        int b=3;
        double cal=a/b;//Its not good conversion
      //  System.out.println("student calculation:"  +cal);

        double calculate = (double) a/b;
        System.out.println("student calculation:"  +calculate);

        //7️⃣ byte & short Conversion Awareness

        byte rating = 4;
        int totalScore = rating * 10;
        System.out.println("student rating:"  +rating);

        //8️⃣ char Conversion (ASCII Awareness)
        //Student grade stored as character.

        char grade = 'A';
        int value = grade;
        System.out.println("student Grade:"  +value);

        //9️⃣ boolean Conversion Rule (Strict 🔒)
        // boolean cannot be converted to or from any other data type

        boolean isPassed = true;
       // int result = isPassed; compile time error

        //Product price and discount percentage.
        double price = 10000;
        int discountpercentage = 15;

        double discountAmount = price * discountpercentage /100;
        double finalPrice = price - discountAmount;
        System.out.println("product Final Price:"  +finalPrice);
















    }
}
