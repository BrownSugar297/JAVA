
package com.mycompany.operator;

public class Unary2 {
    
    public static void main(String[] args) {
        
    /*   
        int x = 25;              
        int y;                     // POST INCREMEN
        
        y = x++;  
        System.out.println("y = "+y);
        
        y = x;
         System.out.println("y = "+y);
     
      */
    
         
      int x = 25;                 //PRE INCREMENT
      int y;
      
      y = ++x;
      System.out.println("y = "+y);
        
      y = x;
      System.out.println("y = "+y);
    }
    
}
