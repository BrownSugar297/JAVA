
package com.mycompany.operator;


public class Unary3 {
    
    public static void main(String[] args) {
        
        int x = 25;
        int y;
        
        y = --x;      // x = 24
        System.out.println("y = "+y);
        
        y = x--;      // x = 24
        System.out.println("y = "+y);     // NEXT TIME WHEN FOUND X,THEN + OR -
        
        y = x++;      // x = 23
        System.out.println("y = "+y);
        
        y = x++;      // x = 24
        System.out.println("y = "+y);
    }
    
}
