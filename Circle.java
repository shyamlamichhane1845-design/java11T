//10. **Area of a Circle:**
//  Ask the user to enter the radius and calculate the area of the circle.
//Formula: \\(Area = 3.14 \times r \times r\\)


import java.util.Scanner;
public class Circle {
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);
    double radius, Area;


   System.out.print("Enter the radius of circle:");
   radius = sc.nextDouble();

   Area = 3.14*radius*radius;


  System.out.println("the radius of circle is:" +Area);


    }
}
