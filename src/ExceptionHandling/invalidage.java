package ExceptionHandling;

public class invalidage extends RuntimeException {
    invalidage(String msg) { //constructor
        super(msg);
    }
}
class Driver{
        static void checkAge(int age){
            if(age<18){
                throw new invalidage("age must be over 18");
            }
            System.out.println("you are eligible");
        }
        public  static void main(String[] args){
            checkAge(15);
        }
}


