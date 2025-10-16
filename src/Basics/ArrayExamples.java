package Basics;

import java.util.Arrays;

public class ArrayExamples {
    int array1[]=new int[5];//declaration and instantiation  of array
    int array2[]={2,3,4,5,6};//declaration, instantiation and initialization

    void displayAnonymousArray(int arr[]){
        System.out.println("Anonymous Array below:");

        for (int i :
                arr) {
            System.out.println(i);
        }
    }

    public static void main(String[] args) {
        ArrayExamples arrayExamples=new ArrayExamples();
        arrayExamples.array1[0]=1;
        System.out.println(arrayExamples.array1[3]);
        System.out.println("Array2:");
        for (int a :
                arrayExamples.array2) {
            System.out.println(a);

        }
        arrayExamples.displayAnonymousArray(new int[]{4,5,8,9,12});//Passing anonymous array to the method

        int arr1[]={3,4,5,6,7,8,2};

        System.out.println(arr1);
        int arr2[]=new int[4];
        //Copying an Array in Java
        System.arraycopy(arr1,1,arr2,0,4);
        System.out.println("Copying array:");
        for (int a :
                arr2) {
            System.out.println(a);
        }

        //Below is the way to create clone of array in java. Only values are copied objects are different
        int cloneArray[]=arr1.clone();
        System.out.println("Clone Array below:");
        for (int a :
                cloneArray) {
            System.out.println(a);
        }


    }
}
