package generic_demo;

@SuppressWarnings("unchecked")
public class GenericArray<T> {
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
    public static void main(String[] args){
        GenericArray<Integer> g = new GenericArray<>();
        g.append(20);
        g.append(40);

        g.display();
    }
}

