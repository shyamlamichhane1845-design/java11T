//19. **Comparison:** Accept two numbers and display the results of the following comparisons:
//- First number greater than second
 //- First number less than second
// - Both numbers equal
// - Both numbers not equal
import java.util.Scanner;
public class Comparison {
 public static void main(String[] args) {
    
 Scanner sc = new Scanner(System.in);
 
 System.out.print("Enter the first number:");
 int a = sc.nextInt();

 System.out.print("Enter the second number:");
 int b = sc.nextInt();

 if(a>b){
   System.out.println("first number is greater");

 }
  else if(a<b){
    System.out.println("second number is greater");
  }

   else if(a==b){
     
    System.out.println("number is equal");

   }

   System.out.println("numbers are not equal");

 }
    
}