package Mulithreading.ExecutorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Task1 extends Thread{
    @Override
    public void run() {
        System.out.println("Task1 started!!!");
        for(int i=0;i<100;i++) {
            System.out.print(i+" ");
        }
        System.out.println("Task1 done!!!");
    }
}

class Task2 implements Runnable{
    @Override
    public void run() {
        System.out.println("Task2 started!!!");
        for(int i=0;i<100;i++) {
            System.out.print(i+" ");
        }
        System.out.println("Task2 done!!!");
    }
}

public class ExecutorService1 {
    public static void main(String[] args) {
        //The Java ExecutorService is the interface which allows us to execute tasks on threads asynchronously.
        ExecutorService executorService= Executors.newSingleThreadExecutor();//It provides instance of ExecutorService through which we can run 1 thread a time
        executorService.execute(new Task1());
        executorService.execute(new Thread(new Task2()));

        executorService.shutdown();//We have to shutdown executor service
    }
}
