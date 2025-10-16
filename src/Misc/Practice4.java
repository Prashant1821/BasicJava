package Misc;

class Parent {
    public String data="a";
    public Parent(){
        System.out.println("Parent");
    }
    public void hello()
    {
        System.out.println("Hello Parent");
    }

    public Object hi()
    {
        return 1;
    }

}

class Child extends Parent{
    public String data="b";
    public Child(){
        System.out.println("Child here");
    }
    public void hello()
    {
        System.out.println("Hello Child");
    }
    public Integer hi()
    {
        return 2;
    }
}
public class Practice4 {
    public static void main(String[] args) {
        Parent obj=new Child();
        Child child=new Child();
        System.out.println(obj.data);
        System.out.println(child.data);
        obj.hello();
        child.hello();

        System.out.println(obj.hi());
        System.out.println(child.hi());
    }
}
