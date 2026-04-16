
package com.mycompany.operator;



import java.util.Scanner;


public class Arithmetic2 {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
          int num1,num2,result;
          
         System.out.print("Enter first number : ");
         num1 = input.nextInt();
         
         System.out.print("Enter second number : ");
         num2 = input.nextInt();
       
         result = num1 + num2;
        
        System.out.println("Sum is : " +result);
        
        result = num1 - num2;
        
        System.out.println("Sub is : " +result);
        
        result = num1 * num2;
        
        System.out.println("Multi is : " +result);
        
        double result2 = (double) num1 / num2;   //type casting
        
        System.out.println("Div is : " +result2);
        
        
        result = num1 % num2;
        
        System.out.println("Rem is : " +result);
        
        
    }
    
}
