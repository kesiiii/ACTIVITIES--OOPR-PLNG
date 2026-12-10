package com.mycompany.week_13_assignment_no_2;

import java.util.Scanner;

public class Week_13_Assignment_No_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int size;
        
        System.out.println(" Enter Array Size: ");
        size = scanner.nextInt();
        
        int[] num = new int[size];
        
        System.out.print(" Enter " + size + " numbers: ");
        
        for (int i = 0; i<size; i++) {
            num[i] = scanner.nextInt();
        }
        int high = num[0];
        for (int i = 0; i<size; i++) {
            if (num[i] > high) {
                high = num[i];
            }
        }
        System.out.println("the highest is: " + high);
        
        System.out.println("The difference from the Highest are: ");
        
        for (int i = 0; i < size; i++) {
            int dif = high - num[i];
            System.out.println(high + " - " + num[i] + " = " + dif);
        }
        scanner.close();
    }
}
