//13. **Distance Converter:** Accept distance in kilometers 
//and convert it into meters and centimeters.


import  java.util.Scanner;
public class Converter {
    public static void main(String[] args) {
        
     Scanner sc = new Scanner(System.in);
    

     System.out.print("Enter the distance:");
     double km = sc.nextDouble();

     double kilometers = km * 1000;
     double centimeters = km * 100000;

     System.out.println(kilometers);
     System.out.println(centimeters);


    }
}
