package generic_demo;

public class ObjectClass {
    public static void main(String[] args){
        Object obj = new String("Hi");
        //obj = new Integer(10);  cannot change to string
        //at runtime we know
        String str = (String)obj;
    }
}
