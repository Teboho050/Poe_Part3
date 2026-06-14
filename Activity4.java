/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.activity4;
 import java.util.Scanner;
/**
 *
 * @author Student
 */
public class Activity4 {

  
// Method to check gender
public static String checkGender(char gender) {
if (gender == 'F' || gender == 'f') {
return "You are female";
} else if (gender == 'M' || gender == 'm') {
return "You are male";
} else {
return "Please enter either M/m or F/f";
}
}

public static void main(String[] args) {
Scanner input = new Scanner(System.in);

System.out.print("Enter gender (M/F): ");
char gender = input.next().charAt(0);

String result = checkGender(gender);
System.out.println(result);
}
}
       
   
