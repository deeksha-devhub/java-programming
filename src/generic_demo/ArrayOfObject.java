package generic_demo;

public class ArrayOfObject {
    public static void main(String[] args){
        Object obj[] = new Object[3];
        obj[0] = "hi";
        obj[1] = true; //no type safty
        obj[2] = Integer.valueOf(10); //no type safty

        String str;
        for(int i=0; i<3; i++){
            str = (String)obj[i]; //at runtime error shows
            System.out.println(str);
        }
    }
}
//we don't know error at compile time
//generic is better