
package com.mycompany.operator;

import java.util.Scanner;


public class Temperature {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double cels, farn;
        
        System.out.print("Enter Celsius : ");
        cels = input.nextDouble();
        
        farn = 1.8 * cels + 32;;    // FARENHEIT TO CELSIUS = 0.56 * (F - 32)
        
        System.out.println("Farenheit : "+farn);
    }
    
}
