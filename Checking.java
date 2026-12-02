//17. **Positive, Negative, or Zero:** Accept a number and 
//determine whether it is positive, negative, or zero using relational operators.

import java.util.Scanner;
public class Checking {
    public static void main(String[] args) {
         
    Scanner sc = new Scanner(System.in);
    
    System.out.println("Enter the number:");
     int num = sc.nextInt();
     

     if(num>0){
      System.out.println("The num is positive");
      
     } else if (num<0){
        System.out.println("The num is negtive");
     }
      else {
        System.out.println("The num is zero:");
      }


    }
}
