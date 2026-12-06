package com.autoAPPY_OFF_CAMPUS_DRIVE_3_APRIL_2026;

public class Amstrog {

    public static void main(String[] args) {

        int num = 153;

        int original = num;

        int sum = 0;

        while (num > 0) {

            int digit = num % 10;

            sum = sum + (digit * digit * digit);

            num = num / 10;

        }

        if (original == sum) {

            System.out.println(original + " is an Armstrong Number");

        } else {

            System.out.println(original + " is not an Armstrong Number");

        }

    }

}