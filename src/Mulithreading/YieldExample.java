package Mulithreading;

class  ThreadApp4 extends Thread{
    @Override
    public void run() {
        for (int i=0;i<5;i++){
            System.out.println("run executed by:"+Thread.currentThread().getName());
            Thread.yield();
        }

    }
}
public class YieldExample {
    public static void main(String[] args) {
        ThreadApp4 thread1=new ThreadApp4();
        thread1.setPriority(Thread.MIN_PRIORITY);
        thread1.start();
        for (int i=0;i<5;i++){
            System.out.println("main method executed by:"+Thread.currentThread().getName());
        }

    }
}
