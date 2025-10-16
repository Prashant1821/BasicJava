package Mulithreading;

class PrintNumber{

    int number;
    boolean flag=false;
    public synchronized void putNumber(int number) throws InterruptedException {
        while (flag) {
            wait();
            Thread.sleep(1000);
        }
        this.number = number;
        System.out.println("Producer:"+number);
        flag=true;
        notify();
    }

    public synchronized void getNumber() throws InterruptedException {
        while (!flag) {
            wait();
            Thread.sleep(1000);
        }

        System.out.println("Consumer:"+number);
        flag=false;
        notify();
    }
}

class Producer extends Thread{
    PrintNumber printNumber;
    int number=0;
    Producer(PrintNumber printNumber){
        this.printNumber=printNumber;
        this.start();

    }
    @Override
    public void run() {
        while (true){

            try {
                printNumber.putNumber(number++);
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

    }
}

class Consumer extends Thread{
    PrintNumber printNumber;
    Consumer(PrintNumber printNumber){
        this.printNumber=printNumber;
        this.start();
    }

    @Override
    public void run() {
        while (true) {
            try {
                printNumber.getNumber();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        }
    }
}

public class ProducerConsumerExample {

    public static void main(String[] args) {
        PrintNumber printNumber=new PrintNumber();
        Producer producer=new Producer(printNumber);
        Consumer consumer=new Consumer(printNumber);
    }
}
