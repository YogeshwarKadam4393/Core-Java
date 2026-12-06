package com.autoAPPY_OFF_CAMPUS_DRIVE_3_APRIL_2026;

public class Reverse_Each_Word_In_String {

    public static void main(String[] args) {

        String str = "Hello World";

        String rev = "";

        String[] words = str.split(" ");

        for (int i = 0; i < words.length; i++) {

            String word = words[i];

            for (int j = word.length() - 1; j >= 0; j--) {

                rev = rev + word.charAt(j);

            }

            rev = rev + " ";

        }

        System.out.println("Original String: " + str);

        System.out.println("Reverse String: " + rev);

    }

}
