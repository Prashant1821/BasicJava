package JAVA8;

import java.util.*;
import java.util.stream.Collectors;

class Laptop{
    private int id;
    private String company;
    private Double price;

    public Laptop(int id, String company, Double price) {
        this.id = id;
        this.company = company;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Laptop{" +
                "id=" + id +
                ", company='" + company + '\'' +
                ", price=" + price +
                '}';
    }

    public double priceIncrement(double price)
    {
        return this.getPrice()+price;
    }
}

public class FilterDemo3 {
    public static void main(String[] args) {
        List<Laptop> laptopList= Arrays.asList(new Laptop(1,"Dell",35000.0),
                                               new Laptop(2,"HP",32000.0),
                                                new Laptop(3,"Acer",48000.0));
        System.out.println("Laptop List:"+laptopList);

        Map<Character, List<Laptop>> collect = laptopList.stream().collect(
                Collectors.groupingBy(e -> e.getCompany().charAt(0)));
        System.out.println(collect);
        //filter based on price
        laptopList.stream().filter(i->i.getPrice()>=35000.0).forEach(n-> System.out.println(n.toString()));



        Map<Integer, String> sortedList = laptopList.stream().sorted(Comparator.comparing(Laptop::getPrice).reversed()).collect(Collectors.toMap(Laptop::getId,Laptop::getCompany,(e1, e2)->e1, LinkedHashMap::new));
        System.out.println("Sorted"+sortedList);

        //other way to reverse
        Map<Integer, String> sortedList2 = laptopList.stream().sorted((a, b) -> a.getPrice().compareTo(b.getPrice())*-1).collect(Collectors.toMap(Laptop::getId,Laptop::getCompany,(e1, e2)->e1, LinkedHashMap::new));
        System.out.println(sortedList2);

        Map<Integer, String> sortedList3 = laptopList.stream().sorted(Comparator.comparing(x->x.getPrice())).collect(Collectors.toMap(x->x.getId(),x->x.getCompany(),(e1, e2)->e1, LinkedHashMap::new));
        System.out.println(sortedList3);




        Laptop l=new Laptop(1,"Dell",35000.0);
        String hi = Optional.ofNullable(l)
                .map(u -> u.getCompany()).orElse("Hi");
        System.out.println("hi:"+hi);


        String input="swiss";

        Character firstNonRepeating = input.chars().mapToObj(c -> (char) c).filter(c -> input.indexOf(c) == input.lastIndexOf(c)).findFirst().get();
        System.out.println("firstNonRepeating:"+firstNonRepeating);

        List<Integer> intList=Arrays.asList(1,2,3,4);

        //Operations
        intList.stream().min(Comparator.comparing(Integer::valueOf)).ifPresent(System.out::println);
        intList.stream().max(Comparator.comparing(Integer::valueOf)).ifPresent(System.out::println);
        intList.stream().reduce((a,b)->a+b).ifPresent(System.out::println);
        int sum = intList.stream().mapToInt(i -> i).sum();
        System.out.println("Sum:"+sum);
        intList.stream().mapToInt(i->i).average().ifPresent(System.out::println);
        long count = intList.stream().count();
        System.out.println("COunt:"+count);
        //end

        //We can use summary statistics for IntStream
        int min = intList.stream().mapToInt(i -> i).summaryStatistics().getMin();
        System.out.println(min);
        int max = intList.stream().mapToInt(i -> i).summaryStatistics().getMax();
        System.out.println(max);
        long sum1 = intList.stream().mapToInt(i -> i).summaryStatistics().getSum();
        System.out.println(sum1);
        double average = intList.stream().mapToInt(i -> i).summaryStatistics().getAverage();
        System.out.println(average);
        long count1 = intList.stream().mapToInt(i -> i).summaryStatistics().getCount();
        System.out.println(count1);

    }

}
