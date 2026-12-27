package collections.ArrayList;

import java.util.*;
public class ListDemo {
    public static void main(String[] args)
    { //create object of arrayList
        ArrayList<Integer> al1 = new ArrayList<>(20/*initialsize*/); //these are generic so mention <>
        ArrayList<Integer> al2 = new ArrayList<>(List.of(50,60,70,80,90)); //directly giving values

        /*
        al1.add(10);
        al1.add(1,5);

        al1.addAll(al2);
        al1.addAll(2,al2);

        System.out.println("al1: "+al1);
        System.out.println("al2: "+al2);

        al1.clear();
        System.out.println("al1 cleared: "+al1);

        System.out.println("Is al1 have value 30: "+al1.contains(30));

        System.out.println("Element at index 3 in al2 : "+al2.get(3));
        try {
            System.out.println("Element at index 10 in al2: "+al2.get(10));
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("Index of 10 in al2(not present): "+al2.indexOf(10));
        System.out.println("Index of 50 in al2: "+al2.indexOf(70));

        al2.set(2,7);//replace 7 at index 2
        System.out.println("Al2: "+al2);

         */
        System.out.println("For loop");
        for(int i=0; i<al2.size(); i++){
            System.out.println(al2.get(i)); //cannot use al2[i], because it is generic obj,(not array)
        }
        System.out.println("For each loop");
        for(int x: al2){
            System.out.println(x); //cannot use al2[i], because it is generic obj,(not array)
        }

    }
}
