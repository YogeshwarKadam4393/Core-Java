package com.autoAPPY_OFF_CAMPUS_DRIVE_3_APRIL_2026;

public class Reverse_The_String_Type_03_using_StringBuilder {

    public static void main(String[] args) {

        String str = "Hello World";

        StringBuilder sb = new StringBuilder();

        sb.append(str);

        System.out.println("Original String: " + str);

        System.out.println("Reversed String: " + sb.reverse());

    }
}