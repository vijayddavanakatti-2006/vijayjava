import java.sql.SQLOutput;

public class mom {
    void cook(){
        System.out.println("cooking....");
    }
}
class dad extends mom{
    void work(){
        System.out.println("working...");
    }
}
class son extends dad{
    void flurt(){
        System.out.println("flurting...");
    }
}
class  driver{
    static void main(String[] args) {
        mom a=new mom();
                a.cook();
        dad d = new dad();
                d.work();
                d.cook();
        son s = new son();
        s.flurt();

    }
}
