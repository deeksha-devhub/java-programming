package abstract_class;

abstract class Animal {
    abstract void sound();
    abstract void eat();
}
class Dog extends Animal{
    @Override
    void sound() {
        System.out.println("Dog barks");
    }

    @Override
    void eat() {
        System.out.println("Dog eats");
    }
}
class Cat extends Animal{
    @Override
    void sound() {
        System.out.println("Cat meows");
    }

    @Override
    void eat() {
        System.out.println("Cat drinks");
    }
}
class Anim{
    public static void main(String[] args){
        Animal a;
        a = new Dog();
        a.sound();
        a.eat();

        Animal b;
        b = new Cat();
        b.sound();
        b.eat();

        Dog d = new Dog();
        d.sound();
        d.eat();

        Cat c = new Cat();
        c.sound();
        c.eat();
    }

}
