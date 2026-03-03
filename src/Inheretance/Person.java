package Inheretance;

public class Person {
    String firstname;
    String lastname;
    Person(String firstname,String lastname){
        this.firstname=firstname;
        this.lastname=lastname;
    }
}
class student extends Person{
    int usn;
    student(String firstname,String lastname,int usn){
        super(firstname,lastname);
        this.usn=usn;

    }
    void display(){
        System.out.println("Name:"+firstname+lastname);
        System.out.println("USN:"+usn);
    }
}
class Driver {
    public static void main(String[] args) {
        student s1 = new student("vijay", "   devraj", 123);
        s1.display();
    }
}