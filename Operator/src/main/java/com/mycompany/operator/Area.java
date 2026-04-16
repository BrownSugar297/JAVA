
package com.mycompany.operator;

import java.util.Scanner;



public class Area {
    
    public static void main(String[] args) {
     
     Scanner input = new Scanner(System.in); 
     
     double base, height, area;
     
        System.out.print("Enter Base : ");
        base = input.nextDouble();                   // AREA OF A TRIANGLE
        
        System.out.print("Enter Height : ");
        height = input.nextDouble();
        
        area = .5 * base * height;
        
        System.out.println("Area is : "+area);
    }
}
