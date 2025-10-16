package Basics;

interface Printable{
    void print();
    default void display(){
        System.out.println("Hi Drawable");
    }
}
class Drawing{
    void print(){
        System.out.println("Print");
    }

}


class Rectange extends Drawing implements Printable{

    @Override
    public void print() {
        System.out.println("Printing in Child");
    }


}
public class MultipleInheritance2 {
    public static void main(String[] args) {
        Rectange rectange=new Rectange();
        rectange.print();

        Drawing drawing=new Rectange();
        drawing.print();

    }
}
