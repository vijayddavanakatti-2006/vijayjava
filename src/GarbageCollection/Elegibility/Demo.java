package GarbageCollection.Elegibility;

public class Demo {
    public void finalize(){
        System.out.println("GARBAGE COLLECTED");
    }
    public static void main(String[] args){
        for(int i=0; i<10000; i++) {
            Demo obj = new Demo();
            obj = null;
        }
        System.gc();
    }
}
