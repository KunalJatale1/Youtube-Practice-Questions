package com.youtube.practice;

import java.util.Scanner;


public class EvenNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        // write a program to check whether given number is even or odd
        if (num % 2 == 0) {
            System.out.println(num + " is even");
        } else {
            System.out.println(num +	 " is odd");
        }

        sc.close();
    }
}
