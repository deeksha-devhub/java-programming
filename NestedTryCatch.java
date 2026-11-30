package Exception;

public class NestedTryCatch {
    public static void main(String[] args){
    try{
        int a[] = {10,0,8,4,6};
        try{
            int b = a[0]/a[1];
            System.out.println(b);
        }catch(ArithmeticException e){
            System.out.println(e);
        }
        System.out.println(a[10]);
    }catch(ArrayIndexOutOfBoundsException e) {
        System.out.println(e);
    }

    }
}
