package Practices;

import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;




public class InterviewQues {
    public static void main(String[] args) {
        Predicate<Integer> greater=(x)->x>10;
        System.out.println(greater.test(8));

        BiPredicate<Integer,Integer> greater2=(x,y)->x>y;
        System.out.println(greater2.test(8,10));

        Function<Integer,Integer> add=(a)->a+10;
        System.out.println(add.apply(20));

        BiFunction<Integer,Integer,Integer> add2=(a,b)->a+b;
        System.out.println(add2.apply(2,3));

        Consumer<String> hello=(x)-> System.out.println("Hello "+x);
        hello.accept("Pawan");

        BiConsumer<String,String> hello2=(x,y)-> System.out.println("Hello "+x+" and "+y);
        hello2.accept("Pawan","Kalyan");

        Map<String,Integer> map=new HashMap<>();
        map.put("a",3);
        map.put("b",1);
        map.put("c",2);


        System.out.println(map);
        System.out.println("Entry set"+map.entrySet());
        Map<String, Integer> newMaps =map.entrySet().stream().sorted(Comparator.comparing(Map.Entry::getValue)).collect(Collectors.toMap(x -> x.getKey(), x -> x.getValue(),(e1,e2)->e1,LinkedHashMap::new));
        System.out.println("New map:"+newMaps);
        Map<String,Integer> newMap=new HashMap<>();
        Map<String, Integer> collect = map.entrySet().stream().sorted(Map.Entry.comparingByValue()).collect(Collectors.toMap(x -> x.getKey(), x -> x.getValue(),(e1,e2)->e1,LinkedHashMap::new));
        Map<String, Integer> reversed = map.entrySet().stream().sorted(Map.Entry.<String,Integer>comparingByValue().reversed()).collect(Collectors.toMap(x -> x.getKey(), x -> x.getValue(),(e1,e2)->e1,LinkedHashMap::new));

        List<Map.Entry<String, Integer>> list = map.entrySet().stream().sorted(Map.Entry.comparingByValue()).collect(Collectors.toList());
        System.out.println(collect);
        System.out.println(reversed);
        System.out.println(list);


        int arr[][] =  {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        //rotate(arr);
        rotate2(arr);
        System.out.println("Rotated Image");

        /*for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }*/

    }

    private static void rotate2(int[][] matrix) {
        int rows=matrix.length;
        int cols=matrix[0].length;

        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++)
            {


                matrix[i][j]=matrix[j][i];
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols / 2; j++) {
                int temp = 0;
                temp = matrix[i][j];
                matrix[i][j] = matrix[i][rows - 1 - j];
                matrix[i][rows - 1 - j] = temp;
            }
        }

        System.out.println("transposed");


        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }


    public static void rotate(int[][] matrix) {
        int rows=matrix.length;
        int cols=matrix[0].length;
        int[][] resultMatrix=new int[rows][cols];

        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++)
            {
                resultMatrix[j][rows-i-1]=matrix[i][j];
            }
        }
        for (int i = 0; i < resultMatrix.length; i++) {
            for (int j = 0; j < resultMatrix.length; j++) {
                System.out.print(resultMatrix[i][j] + " ");
            }
            System.out.println();
        }
        matrix=resultMatrix;

    }


}
