package Collection;

import java.util.*;

public class CollectionsMethods {
//The Java Collections class, java.util.Collections, contains a long list of utility methods for working with collections in Java
    public static void main(String[] args) {
        List<String> list1=new ArrayList<>();
        //AddAll
        Collections.addAll(list1,"abc","ghi","def","bcd","a");
        System.out.println("List1:"+list1);

        //find index of element using binarySearch()
        int ind = Collections.binarySearch(list1, "def");
        System.out.println("Index is:"+ind);

        //copy
        List<String> copyList=new ArrayList<>();//Here destinationList or copy needs to have same no or
        // more elements compared to sourceList else java.lang.IndexOutOfBoundsException will occur
        Collections.addAll(copyList,"abcd","ghij","defg","bcde","ab");
        Collections.copy(copyList,list1);
        System.out.println("Copied List::"+copyList);
        //sort
        Collections.sort(list1);
        System.out.println("Sorted list:"+list1);
        //reverse
        Collections.reverse(list1);
        System.out.println("Reversed list:"+list1);

        //min
        System.out.println(Collections.min(list1));


        //replaceAll
        Collections.replaceAll(list1,"a","d");
        System.out.println("Replaced list:"+list1);

        //Creating immutable set

        Set<Integer> set1=new HashSet<>();
        set1.add(1);
        set1.add(9);
        set1.add(5);
        System.out.println("Set 1:"+set1);
        Set<Integer> immutableSet = Collections.unmodifiableSet(set1);//Here immutableSet is unmodifiable
        // so java.lang.UnsupportedOperationException will be thrown for below operation
        System.out.println("ImmutableSet:"+immutableSet);
        immutableSet.add(2);




    }
}
