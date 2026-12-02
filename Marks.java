//11. **Student Marks:** Accept marks in five subjects. Calculate and display:
    //- Total marks
   // - Average marks
  //  - Percentage


import java.util.Scanner;
public class Marks {
    public static void main(String[] args) {
        

    Scanner sc = new Scanner(System.in);

      System.out.print("Enter the subject 1:");
    double s1 = sc.nextDouble();

      System.out.print("Enter the subject 2:");
      double s2 = sc.nextDouble();


     System.out.print("Enter the subject 3:");
     double s3 = sc.nextDouble();

     
     System.out.print("Enter the subject 4:");
     double s4 = sc.nextDouble();

     
     System.out.print("Enter the subject 5:");
     double s5 = sc.nextDouble();




      double total = s1+s2+s3+s4+s5;

    double average = total / 5;


  double percentage = (total / 500) * 100;

    System.out.println("\nTotal Marks = " + total);
        System.out.println("Average Marks = " + average);
        System.out.println("Percentage = " + percentage + "%");


         sc.close();
    }



}
