package OtherConcepts;
class Add2{
    private String houseName;
    private int pin;

    public Add2(String houseName, int pin) {
        this.houseName = houseName;
        this.pin = pin;
    }


    public Add2(Add2 add) {
        this.houseName = add.getHouseName();
        this.pin = add.getPin();
    }

    public String getHouseName() {
        return houseName;
    }

    public void setHouseName(String houseName) {
        this.houseName = houseName;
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
                "houseName='" + houseName + '\'' +
                ", pin=" + pin +
                '}';
    }
}

class Emp2{
    private String name;
    private Add2 address;

    public Emp2(String name, Add2 address) {
        this.name = name;
        this.address = address;
    }

    public Emp2(Emp2 emp) {
        this.name = emp.getName();
        this.address=new Add2(emp.getAddress());
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Add2 getAddress() {
        return address;
    }

    public void setAddress(Add2 address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Emp{" +
                "name='" + name + '\'' +
                ", address=" + address +
                '}';
    }
}
public class DeepCopy1 {
    public static void main(String[] args) {
        Add2 address=new Add2("Shantiniketan",101);
        Emp2 employee1=new Emp2("Rahul",address);
        Emp2 employee2=new Emp2(employee1);
        address.setHouseName("Bangla");
        System.out.println(employee1);
        System.out.println(employee2);
    }
}
