
package practice;

import java.util.Scanner;

public class Practice7 {
     public static void main(String[] args) {
  Scanner in = new Scanner(System.in);
   
  System.out.print("Input a number: ");
  int num1 = in.nextInt();
   
  for (int i=1; i<11; i++){
   System.out.println(num1 + " x " + i + " = " + 
     (num1 * i));
  }
 }
}

