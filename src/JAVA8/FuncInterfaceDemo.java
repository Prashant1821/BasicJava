package JAVA8;
@FunctionalInterface
interface Funct
{
     public void demo();
}

class Child implements Funct
{

    @Override
    public void demo() {
        System.out.println("Hi from implemented class");
    }

    public void demo2() {
        System.out.println("Hi from implemented class 2");
    }
}
public class FuncInterfaceDemo {
    public static void main(String[] args) {
        Funct funct1=new Child();
        funct1.demo();

        //Using anonymous inner class
        Funct funct2=new Funct() {
            @Override
            public void demo() {
                System.out.println("Hi from anon inner class");
            }
        };

        funct2.demo();

        //Using lambda expression
        Funct funct3=()->
                System.out.println("Hi from lambda exp");

        funct3.demo();


        Funct funct4=new Child()::demo2;
        funct4.demo();
    }


}
