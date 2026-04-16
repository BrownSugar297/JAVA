
package com.mycompany.beginnerjava;

import java.util.Scanner;


public class InputDemo {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int num = 120; 
        
        System.out.print("Enter any number : ");
        num = input.nextInt();
        
        System.out.println("Number = "+num);
   
    }
    
}
