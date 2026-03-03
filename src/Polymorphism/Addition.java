package Polymorphism;

public class Addition {
    int add(int a, int b){
        return a+b;
    }
    int add(int a, int b, int c){
        return a+b+c;
    }
}
class Driver{
    static void main(String[] args){
        Addition obj=new Addition();
        System.out.println(obj.add(10,52, 9));
        System.out.println(obj.add(56, 89, 56));
    }
}