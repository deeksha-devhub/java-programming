package basics;

abstract class Shape {
    abstract void shape();
    abstract void area();
    abstract void perimeter();
}
class RectangleShape extends Shape{

    int length;
    int breadth;

    @Override
    void shape() {
        System.out.println("Rectangle");
    }
    public RectangleShape(int length,int breadth){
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
class CircleShape extends Shape{

    int radius;

    @Override
    void shape() {
        System.out.println("Circle");
    }
    public CircleShape(int radius) {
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
        s1 = new RectangleShape(10,20);
        s1.shape();
        s1.area();
        s1.perimeter();

        System.out.println("============================");

        Shape s2;
        s2 = new CircleShape(5);
        s2.shape();
        s2.area();
        s2.perimeter();

        System.out.println("============================");

        RectangleShape r = new RectangleShape(10,15);
        r.shape();
        r.area();
        r.perimeter();

        System.out.println("============================");

        CircleShape c = new CircleShape(10);
        c.shape();
        c.area();
        c.perimeter();
    }
}