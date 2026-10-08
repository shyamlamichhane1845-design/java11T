//Write a program using StringBuffer that demonstrates all four methods:
   //* `append()`
   //* `reverse()`
   //* `delete()`
   //* `insert()`







public class StringDemonstrate {
    public static void main(String[] args) {
        
    StringBuffer sb = new StringBuffer("hari");
    sb.append("magar");
    sb.reverse();
    sb.delete(0,2);
    sb.insert(5,"lamichhane");
  
    System.out.println(sb);


    }
}
