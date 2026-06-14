/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.activity3;

/**
 *
 * @author Student
 */
public class Activity3 {

// Method to calculate sum
public static int calSum(int num1, int num2) {
return num1 + num2;
}

// Method to calculate average
public static double calAverage(int num1, int num2) {
return (num1 + num2) / 2.0;
}

public static void main(String[] args) {

int num1 = 10;
int num2 = 20;

     int sum = calSum(num1, num2);
     double average = calAverage(num1, num2);

    System.out.println("Sum: " + sum);
   System.out.println("Average: " + average);
}
}
