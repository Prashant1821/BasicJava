package Collection;

import java.util.*;

public class IteratorExample {
    public static void main(String[] args) {
        List<Integer> list1=new ArrayList<>();
        list1.add(5);
        list1.add(3);
        list1.add(9);


        Iterator<Integer> iterator = list1.iterator();//Obtaining iterator object/instance from collection
        //Now iterating the list
        System.out.println("The list:");
        while (iterator.hasNext()){
            System.out.println(iterator.next());

        }

        Set<Integer> set1=new HashSet<>();
        set1.add(4);
        set1.add(2);
        set1.add(9);

        Iterator<Integer> iterator1 = set1.iterator();
        System.out.println("The set:");
        while (iterator1.hasNext()){
            System.out.println(iterator1.next());
        }

        /*We can use Iterator to traverse Set and List collections whereas ListIterator can be used with Lists only.
        Iterator can traverse in forward direction only whereas ListIterator can be used to traverse in both the directions.*/

        ListIterator<Integer> listIterator = list1.listIterator();
        System.out.println("The list through list iterator");
        while (listIterator.hasNext()){
            System.out.println(listIterator.next());
        }
        System.out.println("The reverse list:");
        while (listIterator.hasPrevious()){
            System.out.println(listIterator.previous());
        }
        //java.util.ConcurrentModificationException in below
        /*while (listIterator.hasNext()){
            System.out.println(listIterator.next());
            if (listIterator.next()==3)
                list1.add(7);
        }*/


        Iterator<Integer> iterator2 = list1.iterator();
        System.out.println("Iterating LIST through for each remaining");
        iterator2.forEachRemaining((element)-> System.out.println(element));

        Iterator<Integer> iterator3 = set1.iterator();
        System.out.println("Iterating SET through for each remaining");
        iterator3.forEachRemaining((element)-> System.out.println(element));


        //via for-each loop
        System.out.println("Iterating via foreach loop");
        for (int a :
                list1) {
            System.out.println(a);
        }

        //via foreach method of iterable
        System.out.println("Iterating via foreach method");
        list1.forEach(element-> System.out.println(element));

        System.out.println("Iterating SET via foreach method");
        set1.forEach(System.out::println);
        

    }


}
