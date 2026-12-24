package basics;
abstract class Hospital {
    abstract void appointment();
    abstract void admit();
    abstract void emergency();
    abstract void billing();
}

class MyHospital extends Hospital{

    void myHospital(){

    }
    @Override
    void appointment(){

    }
    @Override
    void admit(){

    }

    @Override
    void billing() {

    }

    @Override
    void emergency() {

    }
}
class hospitalTest{
    public static void main(String[] args){
        Hospital h;
        h = new MyHospital();
        MyHospital m = new MyHospital();

        m.myHospital();
        h.admit();
        h.appointment();
        h.billing();
        h.emergency();

        m.myHospital();
        m.admit();
        m.appointment();
        m.billing();
        m.emergency();
    }
}