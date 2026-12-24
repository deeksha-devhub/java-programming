package basics;
public class Increment {
    static void inc(int x){
        x++;
        System.out.println(x);
    }
    public static void main(String[] args){
        int a=10;
        inc(a);
        System.out.println(a);
    }
}
