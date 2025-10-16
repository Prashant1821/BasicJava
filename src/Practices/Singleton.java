package Practices;

import java.io.*;
import java.lang.reflect.Constructor;

public class Singleton implements Cloneable, Serializable {
    private static Singleton INSTANCE;
    private Singleton()
    {
        if(null!=INSTANCE)
        {
            throw new RuntimeException("You have broken Singleton class!");
        }

    }
    public static Singleton getObject()
    {
        if(INSTANCE==null)
        {
            INSTANCE=new Singleton();
        }
        return INSTANCE;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException();
    }

    public Object readResolve(){
        return INSTANCE;
    }
}
//public enum Singleton {
//    INSTANCE;
//}

class SingleTonExample{
    public static void main(String[] args) throws Exception {

        Singleton obj1=Singleton.getObject();
        System.out.println("1st obj:"+obj1.hashCode());
        Singleton obj2=Singleton.getObject();
        System.out.println("2nd obj:"+obj2.hashCode());

        //Break with Serialization
        //Java's serialization mechanism allows objects to be saved to a file and then reconstructed
        ObjectOutputStream objectOutputStream=new ObjectOutputStream(new FileOutputStream("obj1.txt"));
        objectOutputStream.writeObject(obj1);

        ObjectInputStream objectInputStream=new ObjectInputStream(new FileInputStream("obj1.txt"));
        Singleton obj3=(Singleton)objectInputStream.readObject();
        System.out.println("3rd obj:"+obj3.hashCode());
        //Solution: Override readResolve() — method coming from ObjectInputStream class.

        //Reflection
        //The Java Reflection API can be used to access private constructors
        Constructor<Singleton> constructor = Singleton.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        Singleton obj4 = constructor.newInstance();
        System.out.println("4th obj:"+obj4.hashCode());
        //Solution: Put null check in constructor and throw error
        //We can use ENUM:  enums are used because java ensures internally that the enum value is instantiated only once


        //Cloning
        //The clone() method in Java allows you to create a duplicate object.
        Singleton obj5= (Singleton) obj1.clone();
        System.out.println("5th obj:"+obj5.hashCode());
        //Solution: don’t implement from Cloneable interface or in clone method throw CloneNotSupportedException



    }
}
