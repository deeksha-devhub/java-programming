package Inner_classes;

public class Outerrr {
    static int x = 10;
    int y = 20;

    static class Inner{
        void display(){
            System.out.println(x);
        }
    }
}
class StaticDemo{
    public static void main(String[] args){
        Outerrr.Inner i = new Outerrr.Inner();
        i.display();

        Outerrr o = new Outerrr();
        System.out.println(o.y);
    }
}
