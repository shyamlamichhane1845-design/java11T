//12. **Salary Calculator:** Accept basic salary, house rent allowance (HRA), and dearness allowance (DA).
// Calculate gross salary.
//Formula: Gross Salary = Basic Salary + HRA + DA



import java.util.Scanner;
public class Salary {
    public static void main(String[] args) {
        
   Scanner sc = new Scanner(System.in);

  
   System.out.print("Enter the basic salary:");
    float basicsalary = sc.nextFloat();

   System.out.print("Enter the HRA:");
   float hra= sc.nextFloat();

   System.out.print("Enter the DA:");
   float da= sc.nextFloat();
   
   float  salary = basicsalary + hra + da;

   System.out.println("Gross salary:" +salary);  

    }
}
