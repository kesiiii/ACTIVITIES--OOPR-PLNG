package com.mycompany.week_13_assignment_no_1;

import java.util.Scanner;

public class Week_13_Assignment_No_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size;
        
        System.out.println(" Enter Array Size: ");
        size = scanner.nextInt();
        
        int[] num = new int[size];
        
        System.out.println(" Enter " + size + " numbers: ");
        for (int i = 0; i<size; i++) {
            num[i] = scanner.nextInt();
        }
        System.out.println("Here is the list of Even number/s: ");
        for (int i = 0; i<size; i++) {
            if (num[i] % 2 == 0) {
                System.out.print(num[i] + " ");
            }
        }
        scanner.close();
    }
}
