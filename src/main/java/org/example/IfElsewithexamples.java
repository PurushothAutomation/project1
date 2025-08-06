package org.example;

import java.util.Scanner;

//8th class
public class IfElsewithexamples {

    public static void main(String[] args) {


//        String name = "Purushoth";
//
//        if (name.equals("Purushoth")) {
//            System.out.print("Its is the correct Number");
//
//        } else {
//
//            System.out.print("Its is the wrong number");
//        }

//        System.out.println(10<9);

//        Int comparision

        Scanner Num = new Scanner(System.in);

        System.out.print("Enter your first number");
        int number1 = Num.nextInt();
        System.out.print("Enter your second number");
        int number2 = Num.nextInt();

        if (number1 == number2)
        {
            System.out.print("yes both number are equal");
        }
        else{
            System.out.print("Yes both the numbers are not equal");
        }

    }
}









