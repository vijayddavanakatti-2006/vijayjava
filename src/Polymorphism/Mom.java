package Polymorphism;

public class Mom {
    void cook(){
        System.out.println("INDIAN");
    }
}
class Daughter extends Mom{
    void cook(){
        System.out.println("NORTH INDIAN");
    }
}
class dre{
    static void main(String[] args) {
        Mom m=new Mom();
        Daughter d=new Daughter();
        m.cook();
        d.cook();

    }
}

