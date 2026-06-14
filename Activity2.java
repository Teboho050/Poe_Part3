/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.activity2;

/**
 *
 * @author Student
 */
public class Activity2 {

  
    //1.Display Name and Surname 
    public static void displayName(){
        System.out.println("YourName YourSurname ");
    }
    
    //2.To Calculate and return area of  circle
    public static double calculateArea(double radius){
        return Math.PI * radius * radius;
    }
    
    //Main Method to call the methods 
    public static void main(String[] args){
        
     //Calling method 1
     displayName();
     
     //Calling method 2
     double area = calculateArea(5);
     System.out.println("Area of Circle: " + area);
        
        
    }
}
