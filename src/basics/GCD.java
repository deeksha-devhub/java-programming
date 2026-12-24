package basics;
public class GCD {
    static int gcd(int n, int m){
        while(m!=n){
            if(m>n) m=m-n;
            else n=n-m;
        }
        return n;
    }
    public static void main(String[] args){
        System.out.println(gcd(35,56));
    }
}
