package generic_demo;

public class MyArray<T> {
    T A[] = (T[]) new Object[2];
    int length = 0;

    public void append(T v){
        A[length++] = v;
    }

    public void display() {
        for(int i=0; i<length; i++){
            System.out.println(A[i]);
        }
    }
}
class MyArray2<T> extends MyArray<T> {

}
class Main{
    MyArray<Integer> ma = new MyArray<>();

}
