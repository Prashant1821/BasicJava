package Practices;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

public class TargetNoQuestion {
    public static void main(String[] args) {
        int no=8;
        boolean isPrime = IntStream.rangeClosed(2, no).noneMatch(n -> no % n == 0);
        System.out.println("Is Prime:"+isPrime);


        int array1[]={2,4,9,6,3};
        Arrays.stream(array1).sorted().skip(3-1).findFirst().ifPresent(System.out::println);
        int target=7;

        //1st way
        for(int i=0;i<array1.length;i++){
            for(int j=i+1;j<array1.length;j++){
                if((array1[i]+array1[j])==target)
                {
                    System.out.println(i+"..."+j);
                }

            }
        }


        //2nd way
        Map<Integer,Integer> finalMap=new HashMap<>();
        Integer diff=0;
        for(int i=0;i<array1.length;i++){
            diff=target-array1[i];
            if(finalMap.containsKey(diff)){

                System.out.println(finalMap.get(diff)+".."+i);
            }
            else{

                finalMap.put(array1[i],i);
            }
        }

    }
}
