package Collection;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionExample {
    public static void main(String[] args) {
        Collection<String> collection=new ArrayList<>();
        //ADD
        boolean abc = collection.add("abc");
        System.out.println(abc);
        collection.add("bcd");
        collection.add("cde");
        //Iterate
        for (String a :
                collection) {
            System.out.println(a);
        }

        //Remove
        boolean ab = collection.remove("bcd");
        System.out.println(ab);
        System.out.println(collection);

        //adding a collection to another using addAll(), here elements of passed object is added
        Collection collection1=new ArrayList();
        collection1.add(1);
        collection1.add("abc");
        collection1.addAll(collection);
        System.out.println("New  Collection:"+collection1);


        //adding a collection to another using add() ,here objects are added not elements of passed object
        Collection collection2=new ArrayList();
        collection2.add("xyz");
        collection2.add("cde");
        collection2.add(collection);
        System.out.println("new coll:"+collection2);

        //contains
        System.out.println("If contains::"+collection.contains("abc"));

        System.out.println("If collection2 contains collection:"+collection2.contains(collection));
        System.out.println("If collection1 contains collection:"+collection1.contains(collection));

        //containsAll
        System.out.println("If collection2 containAll coll1:"+collection2.containsAll(collection));
        System.out.println("If collection1 containAll coll1:"+collection1.containsAll(collection));


        //removeAll
        System.out.println("Before RemoveALl:"+collection1);
        collection1.removeAll(collection);
        System.out.println("After remove all:"+collection1);

        collection2.removeAll(collection);
        System.out.println("collection2 after removeAll:"+collection2);

        //remove
        collection2.remove("xyz");
        System.out.println("After remove():"+collection2);
        collection2.remove(collection);
        System.out.println("After removing collection object:"+collection2);


        Collection collection3=new ArrayList();

        collection3.add("pqr");
        collection3.add("abc");

        System.out.println("COllection3:"+collection3);

        //retainAll
        collection3.retainAll(collection);
        System.out.println("Collection retained:"+collection3);




    }


}
