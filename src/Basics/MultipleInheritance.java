package Basics;

interface Drawable{
    void draw();
    default void display(){
        System.out.println("Hi Drawable");
    }
}
interface Showable{
    void show();

}

class Circle implements Drawable,Showable{

    @Override
    public void draw() {
        System.out.println("Basics.Drawing");
    }




    @Override
    public void show() {
        System.out.println("Showing");
    }
}

public class MultipleInheritance {
    public static void main(String[] args) {
        Circle circle=new Circle();
        circle.draw();
        circle.show();
        circle.display();
    }
}
