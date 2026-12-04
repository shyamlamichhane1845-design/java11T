//20. **Logical Operators:** Accept two integer values and check whether:
  //  - Both numbers are positive.
//    - At least one number is positive.
  //  - Both numbers are even.
  import java.util.Scanner;
  public class Logical {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

      

        System.out.print("Enter the first integer:");
         int a= sc.nextInt();


         System.out.print("Enter the second integer:");
         int b = sc.nextInt();
               
          if(a>0 && b>0){

            
         System.out.println("Both are positive:");

          }

           else if (a>0 || b>0){
           System.out.println("At least one is positive:");

           }
           
    }
    
  }