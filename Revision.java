import java.util.Scanner;
public class Revision {

public static void main(String[] args) {

    String name;
    double age;
    double price = 1234;
   boolean doesSuRriseFromWest = false;
  
    
Scanner input = new Scanner(System.in);

System.out.print("Enter a name:");
name = input.nextLine();
System.out.print("Enter a age:");
age = input.nextDouble();




System.out.println("the name of a person is:" +name);
System.out.println("the age of a person is:" +age);
System.out.println("the price of GTA6 is:" +price);
System.out.println("does sun rise from west:" +doesSuRriseFromWest);


input.close();
}


    
}
