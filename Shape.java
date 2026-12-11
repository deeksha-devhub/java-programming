package abstract_class;

abstract class Shape {
    abstract void shape();
    abstract void area();
    abstract void perimeter();
}
class Rectangle extends Shape{

    int length;
    int breadth;

    @Override
    void shape() {
        System.out.println("Rectangle");
    }
    public Rectangle(int length,int breadth){
        this.length = length;
        this.breadth = breadth;
    }
    @Override
    void area() {
        System.out.println("Area: "+(length*breadth));
    }

    @Override
    void perimeter() {
        System.out.println("Perimeter: "+(2*(length + breadth)));
    }
}
class Circle extends Shape{

    int radius;

    @Override
    void shape() {
        System.out.println("Circle");
    }
    public Circle(int radius) {
        this.radius = radius;
    }
    @Override
    void area() {
        System.out.println("Area: "+(Math.PI*radius*radius));
    }

    @Override
    void perimeter() {
        System.out.println("Perimeter: "+(2*Math.PI*radius));
    }
}
class Shapes{
    public static void main(String[] args){
        Shape s1;
        s1 = new Rectangle(10,20);
        s1.shape();
        s1.area();
        s1.perimeter();

        System.out.println("============================");

        Shape s2;
        s2 = new Circle(5);
        s2.shape();
        s2.area();
        s2.perimeter();

        System.out.println("============================");

        Rectangle r = new Rectangle(10,15);
        r.shape();
        r.area();
        r.perimeter();

        System.out.println("============================");

        Circle c = new Circle(10);
        c.shape();
        c.area();
        c.perimeter();
    }
}