package Collection;

import java.util.*;

public class SetExamples {
    public static void main(String[] args) {

        //Hash Set:Dont guarantees order of elements while iterating
        Set<String> set1=new HashSet<>();
        set1.add("pqr");
        set1.add("abc");
        set1.add("xyz");
        set1.add("def");
        set1.add("abc");
        set1.add(null);
        set1.add(null);
        System.out.println("Set 1:"+set1);

        System.out.println("Iterating:");
        //Iterating
        for (String a :
                set1) {
            System.out.println(a);
        }

        //Linked Hash set: Guarantees order of elements while iterating
        Set<String> set2=new LinkedHashSet<>();
        set2.add("pqr");
        set2.add("abc");
        set2.add("xyz");
        set2.add("def");
        set2.add("pqr");
        set2.add(null);
        System.out.println("Set 2:"+set2);
        System.out.println("Iterating:");
        //Iterating
        for (String a :
                set2) {
            System.out.println(a);
        }


        //Tree set: elements will be there in sorted form as it implements SortedSet interface
        Set<String> set3=new TreeSet<>();
        set3.add("pqr");
        set3.add("abc");
        set3.add("xyz");
        set3.add("def");
       // set3.add(null);//dont accept null

        System.out.println("Set 3:"+set3);
        System.out.println("Iterating:");
        //Iterating
        for (String a :
                set3) {
            System.out.println(a);
        }

        //creating an immutable set using java9 method Set.of()
        Set<String> immutableSet = Set.of("abc", "xyz", "ijk");

        System.out.println("Immutable Set:"+immutableSet);
        //immutableSet.add("pqr");//Since its immutable so we cant just modify it-->Exception in thread "main" java.lang.UnsupportedOperationException

        //--------------------------------------SORTED SET-----------------------------------------------
        SortedSet<String> sortSet=new TreeSet<>();
        sortSet.add("def");
        sortSet.add("pqr");
        sortSet.add("abc");
        sortSet.add("xyz");
        //sortSet.add(null);//Not possible
        System.out.println("SortedSet:"+sortSet);
        System.out.println("FirstElement:"+sortSet.first());
        System.out.println("Last Element:"+sortSet.last());

        //Head set:headSet() method returns another SortedSet with all elements that are smaller than (ahead of) a given parameter value
        SortedSet<String> head = sortSet.headSet("pqr");
        System.out.println("HeadSet:"+head);

        //Tail Set:tailSet() method returns another SortedSet with all elements that are greater than or equal to  given parameter value
        SortedSet<String> tailSet = sortSet.tailSet("def");
        System.out.println("Tail Set:"+tailSet);

        //Subset
        SortedSet<String> subset = sortSet.subSet("def", "xyz");
        System.out.println("Subset of sorted Set:"+subset);//(element,element-1)
        //====================================NavigableSet===============================================
        //Make sorted set iterate in descending order using descendingIterator() which  is method of NavigableSet which is also implemented by TreeSet
        TreeSet<String> treeSet=new TreeSet<>();
        treeSet.addAll(sortSet);

        System.out.println("Tree Set:"+treeSet);
        System.out.println("Tree Set in descending order:");
        Iterator<String> iterator = treeSet.descendingIterator();
        while (iterator.hasNext()){
            String element = iterator.next();
            System.out.println(element);
        }

        //descendingSet(): returns a Navigable set in descending order when called using a treeSet
        NavigableSet<String> descendingSet = treeSet.descendingSet();
        System.out.println("Descending Set:"+descendingSet);
        //descendingSet.add(null);
        //Remove and return first element in navigable set-->pollFirst()
        String firstElementRemoved = descendingSet.pollFirst();
        System.out.println("Element Removed:"+firstElementRemoved);
        System.out.println("After Removing first Element from Navigable Set:"+descendingSet);

        //Remove Last element in navigable set-->pollLast()
        String lastElementRemoved = descendingSet.pollLast();
        System.out.println("Element Removed:"+lastElementRemoved);
        System.out.println("After Removing Last Element from Navigable Set:"+descendingSet);





    }
}
