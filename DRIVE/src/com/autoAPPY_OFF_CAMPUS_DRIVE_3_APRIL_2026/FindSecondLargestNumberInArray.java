package com.autoAPPY_OFF_CAMPUS_DRIVE_3_APRIL_2026;

public class FindSecondLargestNumberInArray {

    public static void main(String[] args) {

        int arr[] = {10, 50, 20, 80, 40};

        int largest = arr[0];

        int secondLargest = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > largest) {

                secondLargest = largest;

                largest = arr[i];

            } 
            else if (arr[i] > secondLargest && arr[i] < largest) {

                secondLargest = arr[i];

            }

        }

        System.out.println("Largest Number :- " + largest);

        System.out.println("Second Largest Number :- " + secondLargest);

    }

}