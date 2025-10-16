package Collection;

import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashTable {
    public static void main(String[] args) {
        Hashtable<Integer,String> table1=new Hashtable<>();
        //table1.put(null,null);//Not allowed
        table1.put(1,"A");
        table1.put(3,"B");
        table1.put(2,"X");
        System.out.println("Hash Table:"+table1);

        Set<Integer> integers = table1.keySet();
        Iterator<Integer> iterator = integers.iterator();
        while (iterator.hasNext()){
            Integer a=iterator.next();
            System.out.println(a);
            System.out.println(table1.get(a));
        }
        Set<Map.Entry<Integer, String>> entries = table1.entrySet();
        //Iterating hash table
        for (Map.Entry<Integer, String> e :
                entries) {
            System.out.println(e);
        }

    }
}
