package Exception;
import java.io.*;

public class CheckedUnchecked {
   static void fun1(){
       try {
           FileInputStream fi = new FileInputStream("My.txt");
           System.out.println(fi);
       }
       catch(FileNotFoundException e){
           System.out.println(e);
       }
   }

   static void fun2(){
       fun1();
   }
   static void fun3(){
       fun2();
   }
   static class LowBalanceException extends Exception{
       @Override
       public String toString(){
           return "Balance should not be less than 500";
       }
   }
   public static void main(String[] args){
       fun3();
       try {
           int minBalance = 600;
           if (minBalance < 500) {
               throw new LowBalanceException();
           }else{
               System.out.println(minBalance);
           }
       }catch (LowBalanceException e){
           System.out.println(e);
       }

   }
}
