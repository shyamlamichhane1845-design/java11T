//16. **Even or Odd:** Accept an integer and
 //determine whether it is even or odd using the modulus operator.


import java.util.Scanner;
public class EvenorOdd {
    public static void main(String[] args) {
         
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a integer:");
        int a = sc.nextInt();
         
        if(a%2==0){
        System.out.println("The number is Even:");
        } else{
       System.out.println("The number is odd:" );
        }



    }
}
