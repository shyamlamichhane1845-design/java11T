
//6. **Swap Two Variables:** 
//Declare two integer variables and swap their values using a third variable.


public class Swapping {
    public static void main(String[] args) {
        
        int a = 10;
        int b = 20;

        System.out.println("Before Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        int temp = a;
        a = b;
        b = temp;

        System.out.println("After Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}


    

