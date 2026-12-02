
//. **Addition of Two Numbers:**
 //Accept two numbers from the user and display their sum.
import java.util.Scanner;
public class Addition {
    public static void main(String[] args) {
        
  Scanner sc = new Scanner(System.in);

  int num1, num2 ,sum;

  System.out.print("enter the numbers:");
    num1 = sc.nextInt();

   System.out.print("enter the number:");
     num2 = sc.nextInt();

    sum = num1 + num2;


System.out.println("the sum of two numbers is:" +sum);



    }
}
