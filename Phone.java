package Interfaces;

public class Phone {
    void call(){
        System.out.println("Call");
    }
    void sms(){
        System.out.println("SMs");
    }
}

interface ICamera{
    abstract void click();
    abstract void record();
}

interface IMusicPlayer{
    void play();
    void pause();
    void next();
}

class SmartPhone extends Phone implements ICamera,IMusicPlayer{

    public void Browse(){
        System.out.println("SmartPhone is browsing");
    }
    @Override
    public void click() {
        System.out.println("Click the camera button");
    }

    @Override
    public void record() {
        System.out.println("Record vedio");
    }

    @Override
    public void play() {
        System.out.println("Play the music");
    }

    @Override
    public void pause() {
        System.out.println("Pause the music");
    }

    @Override
    public void next() {
        System.out.println("Tap the next music");
    }
}
class Mobile{
    public static void main(String[] args){
        Phone p = new SmartPhone();
        p.call();
        p.sms();

        SmartPhone s = new SmartPhone();
        s.Browse();
        s.click();
        s.record();
        s.play();
        s.pause();
        s.next();
    }
}