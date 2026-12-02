//15. **Arithmetic Operations:** Accept two integers and display their:
    //- Addition
   // - Subtraction
   // - Multiplication
   // - Division
   //modulus

import java.util.Scanner;
public class Operators {
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter your first integer:");
    int a = sc.nextInt();


    System.out.print("Enter your second integer:");
    int b = sc.nextInt();

     int Addition = a+b;
     
      int subtraction = a-b;

     int multiplication = a*b;

     int division = a/b;

     int  modulus = a%b;


     System.out.println("Addition:" +Addition);
     System.out.println("subtraction:" +subtraction);
     System.out.println("multiplication:" +multiplication);
     System.out.println("modulud:" +modulus);

    }
}
