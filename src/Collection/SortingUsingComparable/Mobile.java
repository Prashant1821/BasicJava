package Collection.SortingUsingComparable;

public class Mobile implements Comparable<Mobile>{

    private String name;
    private long memory;
    private double price;

    public Mobile(String name, long memory, double price) {
        this.name = name;
        this.memory = memory;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getMemory() {
        return memory;
    }

    public void setMemory(long memory) {
        this.memory = memory;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Mobile{" +
                "name='" + name + '\'' +
                ", memory=" + memory +
                ", price=" + price +
                '}';
    }

    @Override
    public int compareTo(Mobile mobile2) {
        if (this.memory>mobile2.memory)
            return 1;
        else if(this.memory<mobile2.memory)
            return -1;
        else
            return 0;
    }
}
