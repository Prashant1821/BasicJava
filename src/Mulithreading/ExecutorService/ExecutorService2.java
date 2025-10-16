package Mulithreading.ExecutorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Task extends Thread{
    int num;
    public Task(int num)
    {
        this.num=num;
    }
    @Override
    public void run() {
        System.out.println("Task "+num+" started!!!");
        for(int i=num*100;i<num*100+100;i++) {
            System.out.print(i+" ");
        }
        System.out.println("\nTask "+num+" done!!!");
    }
}
public class ExecutorService2 {
    public static void main(String[] args) {
        //The ExecutorService helps in maintaining a pool of threads and assigns them tasks.
        ExecutorService executorService= Executors.newFixedThreadPool(2);//newFixedThreadPool method provides us an executorService instance with specific num of active threads
        //so at particular time only these many threads will be active
        executorService.execute(new Task(1));
        executorService.execute(new Task(2));
        executorService.execute(new Task(3));
        executorService.execute(new Task(4));
        executorService.execute(new Task(5));

        executorService.shutdown();
    }
}
