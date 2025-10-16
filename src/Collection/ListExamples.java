package Collection;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ListExamples {
    public static void main(String[] args) {
        List<String> list1=new ArrayList<>();
        list1.add("abc");
        list1.add("");
        list1.add(null);
        list1.add(2,"pqr");//Element at that index will be pushed by 1 index It'll not be replaced
        list1.add(2,"def");
        System.out.println("List1:"+list1);
        System.out.println("Element at 3rd index:"+list1.get(3));


        /*Iterator<String> iterator = list1.iterator();
        while (iterator.hasNext()){
            System.out.println("El:"+iterator.next());
        }*/
        //indexOf
        System.out.println("Index of pqr:"+list1.indexOf("pqr"));

        list1.add("abc");
        System.out.println("List1:"+list1);
        System.out.println("last index:"+list1.lastIndexOf("abc"));


        List<Integer> list2 =new ArrayList<>();
        list2.add(4);
        list2.add(2);
        list2.add(0);
        System.out.println("List2:"+list2);
        //remove
        list2.remove(0);//In case of String list we can remove by value but not in Integer list
        System.out.println("List2 now:"+list2);
        //CLear the list
        list2.clear();
        System.out.println("List2 now:"+list2);

        //Size of list
        System.out.println("Size of list:"+list1.size());

        //Sublist from a list
        List<String> subList = list1.subList(2,5);//(index,index-1)
        System.out.println("Sublist:"+subList);

        //List to set
        Set<String> set1=new HashSet<>();
        set1.addAll(list1);
        System.out.println("Set From List:"+set1);


        //List to array of Object type
        Object[] array1 = list1.toArray();
        System.out.println("Array From List:");
        for (Object o :
                array1) {
            System.out.println(o);
        }

        //List to an array of specific type, we have to pass that specific type array of 0 size in toArray() method
        String[] array2 = list1.toArray(new String[0]);
        System.out.println("Array2 From List:");
        for (String s:
                array2) {
            System.out.println(s);
        }

        //Array to List
        List<String> listFromArray = Arrays.asList(array2);
        System.out.println("List From Array:"+listFromArray);


        List<Integer> arrayList=Arrays.asList(1,5,2);
        System.out.println(arrayList);

        int[] arr={1,2,3,4,5};
        List<Integer> collect = Arrays.stream(arr).boxed().collect(Collectors.toList());
        System.out.println("collect list:"+collect);

        String str="abbcde";
        char[] chars = str.toCharArray();
        List<Character> collect1 = IntStream.range(0, chars.length).mapToObj(i -> chars[i]).collect(Collectors.toList());
        System.out.println("Collect1:"+collect1);


        LinkedList<String> linkedList=new LinkedList<>();
        linkedList.add("abc");
        linkedList.add("xyz");
        linkedList.add("wed");
        linkedList.add(null);
        linkedList.add(2,"dsdds");
        System.out.println("Linked List:"+linkedList);
        System.out.println(linkedList.get(2));


        List<Number> numberList=new ArrayList<>();

        List<Integer> l1 = Arrays.asList(2, 3, 4, 5);
        Integer[] ar1 = l1.toArray(new Integer[0]);

        for (Integer i:
                ar1) {
            System.out.println(i);
        }


    }
}
