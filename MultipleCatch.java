package Exception;

public class MultipleCatch {
    public static void main(String[] args){

        int a[] = {10,0,3,5,8};
        try{
            int b = a[0]/a[1];
            System.out.println(b);
        }
        catch(ArithmeticException e){
            System.out.println(e);
        }
        try{
            System.out.println(a[10]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e);
        }
    }
}
