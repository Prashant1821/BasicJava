package Practices;
class Parent{
    int c=20;
    public Parent(){
        System.out.println("In parent's constructor!!!");
    }
    public  void  disp(){
        System.out.println("hi");
    }
}

public class Pr1 extends Parent{
    static String str="asappjobs";
    int c=40;
    public Pr1() {
        str="abcc";
        System.out.println("In Child Constructor!!"+str.concat("cons"));
    }

    {
        System.out.println("In instance initializer block!!!");
    }
    static {
        System.out.println("STR:"+str);
        str="";
    }
    static {
        System.out.println("In static Block!!!:"+str.concat("static"));

    }

    public static void display(){
        System.out.println("In static method!!!!");
    }

    public static void main(String[] args) {
        Pr1 pr1=new Pr1();
        Pr1.display();
        System.out.println("Main Method!!!");
        Parent p=new Pr1();
        System.out.println(p.c);
        int a=8,b=9;
        System.out.println(a&b);

    }
}
