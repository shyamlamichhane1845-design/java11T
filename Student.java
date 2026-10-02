//Question 1 — Student

//Create a Student class with:

//id
//name
//age

//Create the following overloaded constructors:

//Constructor with no arguments
//Constructor with id and name
//Constructor with id, name, and age

//Create three Student objects using the three different constructors and display their information.







class Studentm {
int id;
String name;
double age;

     

Studentm(){


}


Studentm(int i, String n){
id = i;
name = n;
}

Studentm(int i , String n , double a){
id = i;
name = n;
age = a;

}
void display(){

System.out.println("id:" +id);
System.out.println("name:" +name);
System.out.println("age:" +age);



}
}
public class Student{
public static void main(String[] args) {

    Studentm s1 = new Studentm(1, "ram");
    Studentm s2 = new Studentm(2, "shyam"); 
    Studentm s3 = new Studentm(3, "hari", 20);
    s1.display();
    s2.display();
    s3.display();


}

}



