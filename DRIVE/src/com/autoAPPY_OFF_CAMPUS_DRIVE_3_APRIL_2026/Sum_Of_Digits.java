package com.autoAPPY_OFF_CAMPUS_DRIVE_3_APRIL_2026;

public class Sum_Of_Digits {

    public static void main(String[] args) {

        int num = 12345;

        int sum = 0;

        while (num > 0) {

            int digit = num % 10;

            sum = sum + digit;

            num = num / 10;

        }

        System.out.println("Sum of Digits :- " + sum);

    }

}