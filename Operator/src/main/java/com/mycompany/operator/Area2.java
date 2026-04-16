
package com.mycompany.operator;

import java.util.Scanner;


public class Area2 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        double radius, area;                    // AREA OF CIRCLE
        
        System.out.print("Enter Radius : ");
        radius = input.nextDouble();
        
        area = 3.1416 * radius * radius;
        System.out.println("Area is : "+area);        
    
    }
    
}
