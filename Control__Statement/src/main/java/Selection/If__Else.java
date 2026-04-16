
package Selection;

import java.util.Scanner;


public class If__Else {
    
       public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int num;
        System.out.print("Enter a number: ");
        num = input.nextInt();
        
        if(num > 0){
            System.out.println("Positive");
        }
        else{
            System.out.println("Negative");
        }
        
    }
    
}
