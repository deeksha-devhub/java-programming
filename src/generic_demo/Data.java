package generic_demo;

public class Data<T> {
    private T obj;
    public void setData(T v){
        obj = v;
    }
    public T getData(){
        return obj;
    }
}
class GenericDemo1{
    public static void main(String[] args){
        Data<Integer> d = new Data<>();
        d.setData(3);
        System.out.println(d.getData());
    }
}
