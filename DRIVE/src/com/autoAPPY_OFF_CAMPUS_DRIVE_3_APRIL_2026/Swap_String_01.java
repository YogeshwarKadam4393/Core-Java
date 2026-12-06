package com.autoAPPY_OFF_CAMPUS_DRIVE_3_APRIL_2026;

public class Swap_String_01 {

    public static void main(String[] args) {

        String str = "HELLO WORLD";

        String swappedString = "";

        swappedString = swappedString + str.charAt(str.length()-1);

        for (int i = 1; i < str.length()-1; i++) {

            swappedString = swappedString + str.charAt(i);

        }

        swappedString = swappedString + str.charAt(0);

        System.out.println("Original String: " + str);

        System.out.println("After Swapping: " + swappedString);

    }

}