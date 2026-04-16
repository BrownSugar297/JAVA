
package com.mycompany.beginnerjava;

import java.util.Scanner;


public class InputDemo3 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        double num;
        
        System.out.print("Enter any double value : ");
        
        num = input.nextDouble();
                
        System.out.print("The number is : "+num);
    }
    
}
