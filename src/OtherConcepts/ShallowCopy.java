package OtherConcepts;

class Add{
    private String houseName;
    private int pin;

    public Add(String houseName, int pin) {
        this.houseName = houseName;
        this.pin = pin;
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

class Emp{
    private String name;
    private Add address;

    public Emp(String name, Add address) {
        this.name = name;
        this.address = address;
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

    @Override
    public String toString() {
        return "Emp{" +
                "name='" + name + '\'' +
                ", address=" + address +
                '}';
    }
}
public class ShallowCopy {
    public static void main(String[] args) {
        Add address=new Add("Shantiniketan",101);
        Emp employee1=new Emp("Rahul",address);
        Emp employee2=employee1;
        address.setHouseName("Bangla");
        System.out.println(employee1);
        System.out.println(employee2);
    }
}
