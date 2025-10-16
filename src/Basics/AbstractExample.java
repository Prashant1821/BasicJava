package Basics;

abstract class RateOfInterest{
    int b=20;
    public RateOfInterest(){
        System.out.println("In Abstract class Constructor");
    }
    public abstract void rate();
    public void displayMessage(){
        System.out.println("In method of abstract class");
    }
    static{
        System.out.println("In static block in abstract class");
    }
    static void staticDisplay(){
        System.out.println("In static method in abstract CLass");
    }
    final int a=10;


}

class SBI extends RateOfInterest{

    int a=50;
    int b=40;
    @Override
    public void rate() {
        b=30;

        System.out.println("A:::"+this.b);
        System.out.println("Abstract B:"+super.b);
        System.out.println("RBI rate:"+this.a);
        System.out.println("Abstract A:"+super.a);
        System.out.println("RATE:"+8);
    }
    static {
        System.out.println("In static block in SBI class");
    }
}

class PNB extends RateOfInterest{

    static {
        System.out.println("In static block in PNB class");
    }
    @Override
    public void rate() {
        System.out.println("RBI rate:"+this.a);
        System.out.println("Rate:"+9);
    }
}

public class AbstractExample {

    public static void main(String[] args) {
        RateOfInterest sbiRate=new SBI();
        sbiRate.rate();
        sbiRate.displayMessage();
        RateOfInterest.staticDisplay();
        RateOfInterest pnbRate=new PNB();
        pnbRate.rate();
        pnbRate.displayMessage();
    }

}
