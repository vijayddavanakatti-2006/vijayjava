package Strings.StringsBufferAndBuilder;

public class StringBufferBuilderTest {
    public static void main(String[] args){
        long startTime = System.currentTimeMillis();
        StringBuffer sbf = new StringBuffer("HELLO");
        for(int i=0; i<10000; i++){
            sbf.append("WORLD");
        }
        long stopTime = System.currentTimeMillis();
        System.out.println("Time taken by sbf: " + (stopTime - startTime) + "ms");

        //String Builder
        startTime = System.currentTimeMillis();
        StringBuilder sbl = new StringBuilder("HELLO");
        for(int i=0; i<10000; i++){
            sbl.append("WORLD");
        }
        stopTime = System.currentTimeMillis();
        System.out.println("Time taken by sbl: " + (stopTime - startTime)
        +"ms");
    }
}
