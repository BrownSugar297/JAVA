
package Selection;

import java.util.Scanner;


public class Even__Odd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num;
        System.out.print("Enter a positive integer : ");
        num = input.nextInt();
        
        if(num % 2 == 0){
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }
    }
    
}
