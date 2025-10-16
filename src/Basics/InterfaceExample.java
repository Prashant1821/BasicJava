package Basics;

interface Figures{
    void area(int a,int b);
    public static void displayStatic(){
        System.out.println("In interface static method");
    }
     default void displayDefault(){
        System.out.println("In default method in interface");
        System.out.println("Calling Private Method in Interface");
        this.displayPrivate();

    }
    private void displayPrivate(){
        System.out.println("In private Method in interface");
        System.out.println("Calling private static method" );
        Figures.displayPvtStatic();
    }
    private static void displayPvtStatic(){
        System.out.println("In private Static method in interface");
    }
    int b=10;



}

class Square implements Figures{
    //int b=22;
    @Override
    public void area(int a, int b) {
        System.out.println("Area of square:"+a*b);

        System.out.println("B:"+this.b);
    }
}

public class InterfaceExample {
    public static void main(String[] args) {
        Figures figures=new Square();
        figures.area(10,12);
        Figures.displayStatic();
        figures.displayDefault();


    }
    private class A{
        void   disp(){
            System.out.println("In private CLass");
        }
    }
}


