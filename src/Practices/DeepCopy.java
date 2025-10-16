package Practices;

class Add{
    private String address1;
    private int pin;

    public Add(Add add){
        this.address1=add.address1;
        this.pin=add.pin;
    }
    public Add(String address1, int pin) {
        this.address1 = address1;
        this.pin = pin;
    }

    public String getAddress1() {
        return address1;
    }

    public void setAddress1(String address1) {
        this.address1 = address1;
    }

    public int getPin() {
        return pin;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    @Override
    public String toString() {
        return "Add{" +
                "address1='" + address1 + '\'' +
                ", pin=" + pin +
                '}';
    }
}

class Employee implements Cloneable{
    private int empNo;
    private String name;
    private Add address;

    @Override
    public String toString() {
        return "Employee{" +
                "empNo=" + empNo +
                ", name='" + name + '\'' +
                ", address=" + address.toString() +
                '}';
    }

    public int getEmpNo() {
        return empNo;
    }

    public void setEmpNo(int empNo) {
        this.empNo = empNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Add getAddress() {
        return address;
    }

    public void setAddress(Add address) {
        this.address = address;
    }

    public Employee(int empNo, String name, Add address) {
        this.empNo = empNo;
        this.name = name;
        this.address = address;
    }

    public Employee(Employee employee) {
        this.empNo=employee.empNo;
       // this.address= employee.address;
        this.address=new Add(employee.address);
        this.name=employee.name;
    }
}
public class DeepCopy {
    public static void main(String[] args) {
        Add address=new Add("add1",211001);
        Employee employee=new Employee(101,"Raj",address);
        Employee employee2=new Employee(employee);
        employee.setEmpNo(102);
        address.setAddress1("add2");
        System.out.println("Employee1:"+employee);
        System.out.println("Employee2:"+employee2);
    }
}
