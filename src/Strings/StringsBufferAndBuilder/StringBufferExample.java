package Strings.StringsBufferAndBuilder;

public class StringBufferExample {
    static void StringAppend() {
        StringBuffer sbf = new StringBuffer("HELLO");
        System.out.println("Original String is: " + sbf);
        sbf.append("WORLD");
        System.out.println("New String is: " + sbf);
    }

    static void Stringinsert() {
        StringBuffer sbf = new StringBuffer("HELLO");
        System.out.println("Original String is: " + sbf);
        sbf.insert(2, "WORLD");
        System.out.println("NEW String is: " + sbf);
    }

    static void StringReverse() {
        StringBuffer sbf = new StringBuffer("HELLO");
        System.out.println("NEW String is: " + sbf);
        sbf.reverse();
        System.out.println("new string: " + sbf);
    }

    public static void main(String[] args) {
        StringAppend();
        Stringinsert();
        StringReverse();
    }
}
