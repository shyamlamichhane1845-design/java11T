//user input
//8. **Personal Information:** Ask the user to enter 
//their name, age, address, and phone number. Display the entered information.



    
import java.util.Scanner;
public class Personal {
    public static void main(String[] args) {
        

      String name;
      double age;
      String Address;
      String phonenumber = "9814123435";

      Scanner sc = new Scanner(System.in);
       


     System.out.print("enter the name:");
      name = sc.next();

     System.out.print("enter the age:");
      age = sc.nextDouble();

     System.out.print("enter the Address:");
      Address = sc.next();
     
     


     System.out.println("Name:" +name);
     System.out.println("Age:" +age);
    System.out.println("adress:" +Address);
     System.out.println("phone number:" +phonenumber);

    }


}
