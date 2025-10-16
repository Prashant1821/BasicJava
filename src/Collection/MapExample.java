package Collection;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class MapExample  {
    public static void main(String[] args) {
        Map<Integer ,String> map1=new HashMap<>();
        map1.put(2,"abc");
        map1.put(4,"def");
        map1.put(1,"xyz");
        map1.put(3,"pqr");
        map1.put(3,"ijk");//pqr got ovewritten

        map1.put(null,null);
        System.out.println("Map1:"+map1);
        //Getting value from key
        System.out.println("null value:"+map1.get(null));

        //copy contents of one map to other
        Map<Integer,String> map2=new HashMap<>();
        map2.put(5,"lmn");
        System.out.println("Map2:"+map2);
        map2.putAll(map1);

        System.out.println("Map2 after copying map1 contents:"+map2);

        //GetorDefault
        System.out.println("GetOrDefault:"+map1.getOrDefault(6,"klm"));


        //Checking if key contains in map
        System.out.println("Has key:"+map1.containsKey(5));

        //Checking if value contained in map
        System.out.println("Has value:"+map1.containsValue("ijk"));


        //Iteration in a map
        //Using iterator object on key and value set
        System.out.println("Key Set:"+map1.keySet());

        System.out.println("Iterating the map using iterator of key set");
        Iterator<Integer> iterator = map1.keySet().iterator();
        while (iterator.hasNext()){
            Integer key=iterator.next();
            System.out.println("Key:"+key);
            System.out.println("Value:"+map1.get(key));

        }

        //Using value set
         System.out.println("Value Collection:"+map2.values());
        System.out.println("Iterating the map using values collection");
        Iterator<String> iterator1 = map2.values().iterator();
        while (iterator1.hasNext()){
            System.out.println("Value:"+iterator1.next());
        }

        //For-each loop
        System.out.println("Iterating the map using For each loop");
        for (Integer i:
             map1.keySet()) {
            System.out.println("key:"+i);
            System.out.println("Value:"+map1.get(i));
        }
        //size
        System.out.println("Size of map2:"+map2.size());

        //replace() method:The replace() method will only insert the new value if there is already an existing value mapped to the key.
        String wxy = map2.replace(5, "wxy");
        System.out.println("Map2 after replacing:"+map2);



        //----------------------------------Sorted Map---------------------------------------

        SortedMap<Integer,String> sortMap=new TreeMap<>();
        sortMap.put(3,"abc");
        sortMap.put(1,"xyz");
        sortMap.put(2,"pqr");
        sortMap.put(4,"def");
        //sortMap.put(null,null); //not possible
        System.out.println("Sorted Map:"+sortMap);


        //First Key
        System.out.println("First key:"+sortMap.firstKey());
        //Last Key
        System.out.println("Last key:"+sortMap.lastKey());

        //Head Map:same as headset
        SortedMap<Integer, String> headMap = sortMap.headMap(3);
        System.out.println("Head Map from sorted map:"+headMap);
        //Tail Map
        SortedMap<Integer, String> tailMap = sortMap.tailMap(3);
        System.out.println("Tail map from Sorted map:"+tailMap);

        //SubMap
        SortedMap<Integer, String> subMap = sortMap.subMap(2, 4);
        System.out.println("SubMap:"+subMap);

        //=========================================NavigableMap============================================
        //Reverse Iterating tree map using Navigable Map's descendingKeySet() method. NavigableMap is also impl by TreeMap

        TreeMap<Integer,String> treeMap=new TreeMap<>();
        treeMap.putAll(sortMap);
        System.out.println("Tree Map:"+treeMap);
        Iterator<Integer> iterator2 = treeMap.descendingKeySet().iterator();
        while (iterator2.hasNext()){
            Integer key=iterator2.next();
            System.out.println("Key:"+key);
            System.out.println("Value:"+treeMap.get(key));

        }


        NavigableMap<Integer, String> descendingMap = treeMap.descendingMap();
        System.out.println("Descending Navigable map:"+descendingMap);

        //Remove first entry and return its value
        System.out.println("First entry going to remove:"+treeMap.pollFirstEntry());
        System.out.println("Now map:"+treeMap);

        //Remove last entry and return its value
        System.out.println("Last entry going to remove:"+treeMap.pollLastEntry());
        System.out.println("Now map:"+treeMap);

        //entrySet() method gives us one entry. A Map.Entry maps a single key to a single value. Map and Entry are interface.
        Set<Map.Entry<Integer, String>> entries = map1.entrySet();
        System.out.println("Map1 entries:");
        for (Map.Entry<Integer, String> entry :
                entries) {
            System.out.println(entry);
            System.out.println(entry.getKey());
            System.out.println(entry.getValue());
        }

        List<Integer> c=Arrays.asList(1,2,3,-1,6);
        CopyOnWriteArrayList<Integer> l=new CopyOnWriteArrayList<>(c);
        for(int i=0;i<l.size();i++){
            for(int j=0;j<l.size();j++){
                if((l.get(i)+l.get(j))==0 && i!=j){
                    System.out.println(l.get(i)+l.get(j)+" "+l.get(i)+" "+l.get(j));
                    l.remove(i);
                    l.remove(j);
                }
            }
        }
        System.out.println("FinalList:"+l);

    }
}
