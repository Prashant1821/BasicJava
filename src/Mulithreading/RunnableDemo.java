package Mulithreading;
class ThreadApp2 implements Runnable{

    @Override
    public void run() {
        System.out.println("run method called by Thread:"+Thread.currentThread().getName());
        System.out.println("Thread Group of thread:"+Thread.currentThread().getThreadGroup());
    }
}
public class RunnableDemo {
    public static void main(String[] args) {

        ThreadApp2 threadApp2=new ThreadApp2();
        Thread thread=new Thread(threadApp2);
        thread.start();

        //Naming a thread
        ThreadApp2 threadApp=new ThreadApp2();
        Thread thread2=new Thread(threadApp2,"Thread2");
        thread2.start();




    }
}
