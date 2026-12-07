package Inner_classes;

abstract class My {
    abstract void display();
}
class Outerr{
        public void method() {
            My m = new My() {
                public void display(){
                    System.out.println("Hello");

                }
            };
            m.display();
        }
}
class Anonymous{
    public static void main(String[] args){
       Outerr o = new Outerr();
       o.method();

    }
}
