package Lambda_expression;

@FunctionalInterface
interface MyLambda {
    public void display();
}
class Demo{
    public static void main(String[] args){
       MyLambda m =
           ()->{
               System.out.println("Hello world");
           };
       m.display();
    }
}