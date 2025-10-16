package Basics;

class Parent{

}
public class InstanceOfUses extends Parent{

    public static void main(String[] args) {
        InstanceOfUses instanceOfUses=null;
        System.out.println(instanceOfUses instanceof InstanceOfUses);
        InstanceOfUses i=new InstanceOfUses();
        System.out.println(i instanceof InstanceOfUses);

        System.out.println(i instanceof Parent);
    }
}
