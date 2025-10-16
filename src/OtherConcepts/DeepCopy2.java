package OtherConcepts;
class Add3 implements Cloneable{
    private String houseName;
    private int pin;

    public Add3(String houseName, int pin) {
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

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}

class Emp3 implements Cloneable{
    private String name;
    private Add3 address;

    public Emp3(String name, Add3 address) {
        this.name = name;
        this.address = address;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Add3 getAddress() {
        return address;
    }

    public void setAddress(Add3 address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Emp{" +
                "name='" + name + '\'' +
                ", address=" + address +
                '}';
    }

    @Override
    public Object clone() throws CloneNotSupportedException {   //It’s protected, but we need to override it as public.
        Emp3 emp3=null;
        try{
            emp3= (Emp3) super.clone();
        }
        catch (CloneNotSupportedException e)
        {
            e.printStackTrace();
        }
        emp3.address= (Add3) this.address.clone();
        return emp3;
    }
}
public class DeepCopy2 {
    public static void main(String[] args) throws CloneNotSupportedException {
        Add3 address=new Add3("Shantiniketan",101);
        Emp3 employee1=new Emp3("Rahul",address);
        Emp3 employee2= (Emp3) employee1.clone();
        address.setHouseName("Bangla");
        System.out.println(employee1);
        System.out.println(employee2);
    }
}
