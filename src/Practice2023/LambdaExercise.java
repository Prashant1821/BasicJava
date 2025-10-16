package Practice2023;


import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class LambdaExercise {
    public static void main(String[] args) {
        List<Person> personList= Arrays.asList(
                new Person("Charles","Dickens",60),
                new Person("Lewis","Carrol",42),
                new Person("Thomas","Carlyle",51),
                new Person("Charlotte","Bronte",45),
                new Person("Matthew","Arnold",39)
        );
        //Using just lambda



        //Using Stream API
        //1
        List<Person> sortedList = personList.stream().sorted(Comparator.comparing(Person::getLastName)).collect(Collectors.toList());
        printList(sortedList);
        System.out.println("------------------------------------------------------------------------------");
        //3-Last Name beginning with C
        lastNameC(sortedList);
    }
    //2
    private static void printList(List<Person> list)
    {
        for (Person p :
                list) {
            System.out.println("FirstName:"+p.getFirstName()+" LastName:"+p.getLastName()+" Age:"+p.getAge());
        }
    }

    private static void lastNameC(List<Person> list)
    {
        List<Person> lastNameC = list.stream().filter(person -> person.getLastName().startsWith("C")).collect(Collectors.toList());
        for (Person p :
                lastNameC) {
            System.out.println("FirstName:"+p.getFirstName()+" LastName:"+p.getLastName()+" Age:"+p.getAge());
        }
    }
}
