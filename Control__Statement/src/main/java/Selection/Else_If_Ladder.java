
package Selection;

import java.util.Scanner;


public class Else_If_Ladder {
    
       public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int num;
        System.out.print("Enter a number: ");
        num = input.nextInt();
        
        if(num > 0){
            System.out.println("Positive");
        }
        else if(num<0){
            System.out.print("Negative");
        }
        else{
            System.out.println("Equal to Zero");
        }
        
    }
    
}
