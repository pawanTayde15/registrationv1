package com.api;

import java.util.Scanner;


public class A {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String input = scanner.nextLine();

        if (isPalimdrome(input)){
            System.out.println(input + "is a palimdrome");
        }else {
            System.out.println(input + "is not a palimdrome");
        }

        scanner.close();
    }

    public static boolean isPalimdrome(String str){
        //Remove spaces and convert to lower case
        String cleanedStr = str.replaceAll("\\s+", "").toLowerCase();
        int left = 0;
        int right = cleanedStr.length() - 1;

        while (left < right){
            if (cleanedStr.charAt(left) != cleanedStr.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }




    }

