package com.devops;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter units: ");
        int units = sc.nextInt();

        int bill;

        if (units <= 100) {
            bill = units * 1;
        } else if (units <= 200) {
            bill = units * 2;
        } else {
            bill = units * 3;
        }

        System.out.println("Electricity Bill: " + bill);

        sc.close();
    }
}
