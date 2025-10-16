package JAVA8;

import java.util.function.Function;
import java.util.function.Predicate;

public class MethodReferenceExample {
    public static void main(String[] args) {
        //Runnable by using lambda expression
        Thread thread=new Thread(()-> System.out.println("ThreadName:"+Thread.currentThread().getName()));
        thread.setName("Thread1");
        thread.start();

        //Runnable by passing method in lambda expression
        Thread thread2=new Thread(()->printMessage());
        thread2.setName("Thread2");
        thread2.start();


        //Runnable by Method reference
        Thread thread3=new Thread(MethodReferenceExample::printMessage);
        thread3.setName("Thread3");
        thread3.start();
    }



    private static void printMessage(){
        System.out.println("Thread Name is:"+Thread.currentThread().getName());
    }


}
