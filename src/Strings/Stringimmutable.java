package Strings;

public class Stringimmutable {
    public static void main(String[] args){
        String S1 = "hello";
        S1.concat("world");
        System.out.println(S1);
        String S2 = S1.concat("world");
        System.out.println(S1);
        System.out.println(S2);

    }
}
