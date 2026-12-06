package com.autoAPPY_OFF_CAMPUS_DRIVE_3_APRIL_2026;

public class Palindrome_02 {

    public static void main(String[] args) {

        String str = "madam";

        String rev = "";

        for(int i = str.length() - 1; i >= 0; i--) {

            rev = rev + str.charAt(i);
        }

        if(str.equals(rev)) {

            System.out.println("String is Palindrome");

        } else {

            System.out.println("String is Not Palindrome");
        }
    }
}