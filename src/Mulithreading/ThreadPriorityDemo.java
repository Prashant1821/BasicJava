package Mulithreading;

class ThreadApp3 extends Thread{
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Thread:" + Thread.currentThread().getName());
        }
    }
}
public class ThreadPriorityDemo {

    public static void main(String[] args) {

        System.out.println("Thread:"+Thread.currentThread().getName()+" Priority:"+Thread.currentThread().getPriority());
        Thread.currentThread().setPriority(8);
        ThreadApp3 thread1=new ThreadApp3();
        ThreadApp3 thread2=new ThreadApp3();
        System.out.println("Thread 1 priority:"+thread1.getPriority());
        System.out.println("Thread 2 priority:"+thread2.getPriority());
        thread2.setPriority(Thread.MAX_PRIORITY);
        thread1.setPriority(Thread.MIN_PRIORITY);
        thread1.start();
        thread2.start();

        for (int i=0;i<5;i++){
            System.out.println("Executed by main thread");
        }


    }
}
