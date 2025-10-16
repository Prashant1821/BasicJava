package Practices;

class Address{
    private String address1;
    private int pin;

    public Address(String address1, int pin) {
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
        return "Address{" +
                "address1='" + address1 + '\'' +
                ", pin=" + pin +
                '}';
    }
}
class User{
    private int houseNo;
    private String name;
    private Address address;

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public int getHouseNo() {
        return houseNo;
    }

    public void setHouseNo(int houseNo) {
        this.houseNo = houseNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public User(int houseNo, String name, Address address) {
        this.houseNo = houseNo;
        this.name = name;
        this.address = address;
    }

    @Override
    public String toString() {
        return "User{" +
                "houseNo=" + houseNo +
                ", name='" + name + '\'' +
                ", address=" + address.toString() +
                '}';
    }
}

public class ShallowCopy{
    public static void main(String[] args){
        Address address=new Address("add1",2290);
        User user1=new User(101,"Ram",address);
        User user2=new User(user1.getHouseNo(),user1.getName(),user1.getAddress());
        user1.setName("Lakhan");
        address.setAddress1("add2");//Here if I change the address it'll reflect on both users. Hence both objects will be dependent
        System.out.println(user1.toString());
        System.out.println(user2.toString());

    }






}
