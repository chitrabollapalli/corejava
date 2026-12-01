package com.java.datatypes;

public class StudentMarks {

    public static void main(String args[])
    {

        String studentName= "SrivatsalGoud";
        int studentId=1289;

        int telugu = 90;
        int hindi = 80;
        int english = 70;
        int maths = 65;
        int social = 77;
        int science = 89;

        int totalMarks = telugu + hindi + english + maths + social + science;
        System.out.println("Student datails:"
                +" \n Student Name:" +" " +studentName
                +" \n Student Id:" +" " +studentId
                +" \n Student Marks:" +" " +totalMarks);

    }
}
