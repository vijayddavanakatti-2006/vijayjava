package Strings;

public class StringMethods {
    public static void main(String[] args) {
        String s1 = "JAVA PROGRAMMING";
        String s2 = new String("JAVA PROGRAMMING");
        System.out.println("original string: " + s1);

        //length()
        System.out.println("Length: " + s1.length());

        //charAt()
        System.out.println("character at index 2: " + s1.charAt(2));

        //toUpperCase() and toLowerCase()
        System.out.println("UpperCase: " + s1.toUpperCase());
        System.out.println("LowerCase: " + s1.toLowerCase());

        //equals() and ==
        System.out.println(("Using == " + (s1==s2)));
        System.out.println("Using equals(): " + s1.equals(s2));

        //compareTo -> lexicographical Comparison (ASCII) compare
        System.out.println("compareTo(): " + s1.compareTo(s2));

        //substring()
        System.out.println("Substring 0 to 4: " +s1.substring(0,4));

        //contain()
        System.out.println("contains program  : " +s1.contains("program"));

        //indexOf()
        System.out.println("Index of 'a': " +s1.indexOf('a'));

        //replace()
        System.out.println("Replace java to python: " +s1.replace("java","python"));

        //trip()
        String s3 = "    HELLO WORLD   ";
        System.out.println("Before Trim:" +s3);
        System.out.println("after Trim: " +s3.trim());

        //concat()
        String s4="";
        System.out.println("IS Empty: " +s4.isEmpty());

        //split()
        String  sentance = "java is a Programming langauge";
        String[] arr = sentance.split(" ");

        for(String i :arr){
            System.out.println(i);
        }
    }
}
