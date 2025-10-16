package Lambda;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public class RunnableUsingLambda {

    public static void main(String[] args) {
        Thread thread1=new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Inside run() executed by thread:"+Thread.currentThread().getName()+" using anonymous Inner class");
            }
        });
        thread1.setName("InnerClassThread");
        thread1.start();

        //same using Lambda
        Thread thread2=new Thread(()-> System.out.println("Inside run() executed by thread:"+Thread.currentThread().getName()));
        thread2.setName("lambdaThread");
        thread2.start();


        Thread thread3=new Thread(new FutureTask<>(()->{
            return "Hello";
        }));

    }
}
