package Inner_classes;

public class Outer2 {
    void outerDisplay(){
        class Inner{
            void innerDisplay(){
                System.out.println("Hello");
            }
        }
        Inner i = new Inner();
        i.innerDisplay();
    }
}
class Test2{
    public static void main(String[] args){

        Outer2 o = new Outer2();
        o.outerDisplay();
    }
}
