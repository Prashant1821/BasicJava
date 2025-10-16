package Mulithreading;

class ThreadApp6 extends Thread {
    @Override
    public void run() {


            try {
                for (int i = 0; i < 5; i++) {
                System.out.println("run executed by:" + Thread.currentThread().getName());
                Thread.sleep(2000);//Now child thread will sleep for 2 seconds
                }
            } catch (InterruptedException e) {
                System.out.println("Child thread got interrupted by main thread!!!");
                e.printStackTrace();
            }

    }
}
public class SleepExample {
    public static void main(String[] args) {
        ThreadApp6 thread=new ThreadApp6();
        thread.start();
        //thread.interrupt();//Main thread will interrupt sleeping child thread.

            System.out.println("Main method executed by:"+Thread.currentThread().getName());

    }
}
