package abstract_class;

abstract class KFC {

    void KFC(){

    }
    void makeItem(){

    }
    abstract void billing();
    abstract void offer();
}

class MyKFC extends KFC{

    @Override
    void KFC() {
        super.KFC();
    }

    @Override
    void makeItem() {
        super.makeItem();
    }

    @Override
    void billing() {

    }

    @Override
    void offer() {

    }
}

class Main{
    public static void main(String[] args){
        KFC k;
        k = new MyKFC();
        k.billing();
        k.KFC();
        k.makeItem();
        k.offer();

        MyKFC m = new MyKFC();
        m.billing();
        m.KFC();
        m.makeItem();
        m.offer();
    }
}
