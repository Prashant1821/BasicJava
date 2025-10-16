package IO;

import java.io.*;
import java.time.Period;

class Student{
   private String name;
   private int id=98;


    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public Student() {

    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}

class Employee extends Student implements Serializable{
    private int empId;
    private transient String password;
    public static String company="ITM";
     final int sal=90;

    public Employee(int empId, String password) {


        this.empId = empId;
        this.password = password;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

public class ObjectStreamExample {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        //Student student=new Student("Shraddha",123);
        Employee employee=new Employee(1234,"abc123");
        System.out.println(employee.getId());
        employee.setId(900);
        System.out.println(employee.getId());
        ObjectOutputStream outputStream=new ObjectOutputStream(new FileOutputStream("Object1.txt"));
       // outputStream.writeObject(student);//we have to serialize the object before writing to stream  else exception:java.io.NotSerializableException
        outputStream.writeObject(employee);
        outputStream.flush();
        outputStream.close();

        ObjectInputStream inputStream=new ObjectInputStream(new FileInputStream("Object1.txt"));

        //Student student1 = (Student) inputStream.readObject();
        Employee employee1= (Employee) inputStream.readObject();
        //System.out.println(student1.getId());
        //System.out.println(student1.getName());
        System.out.println(employee1.getEmpId());
        System.out.println(employee1.getPassword());
        System.out.println(Employee.company);
        System.out.println(employee1.sal);
        System.out.println(employee1.getId());


    }
}
