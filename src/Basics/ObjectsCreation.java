package Basics;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class ObjectsCreation implements Cloneable{
    int a=50;

    public static void main(String[] args) throws InstantiationException, IllegalAccessException, CloneNotSupportedException, NoSuchMethodException, InvocationTargetException {
        //1. new keyword
        ObjectsCreation objectsCreation=new ObjectsCreation();
        System.out.println(objectsCreation);

        //2. using Class.newInstance
        ObjectsCreation objectsCreation2 = ObjectsCreation.class.newInstance();
        System.out.println(objectsCreation2);

        //3. CLone method
        ObjectsCreation objectsCreation3= (ObjectsCreation) objectsCreation.clone();
        System.out.println(objectsCreation3);

        //4. using Constructor class newInstance
        Constructor<ObjectsCreation> constructor = ObjectsCreation.class.getConstructor();
        ObjectsCreation objectsCreation4 = constructor.newInstance();
        System.out.println(objectsCreation4);

        //5. Using deserialization

    }
}
