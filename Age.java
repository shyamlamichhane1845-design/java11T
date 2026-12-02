//14. **Age Calculator:** Accept the user's birth 
//year and current year. Calculate their approximate age.




import java.util.Scanner;
public class Age {
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);
      

    System.out.println("Enter the birth year:");
    double br = sc.nextDouble();


   System.out.println("Enter the current year:");
   double cr = sc.nextDouble();
  


    double age = cr-br;
     
    System.out.println("your approximate age is" +age);
    
 


    }
}
