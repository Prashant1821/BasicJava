package StreamInterview;

import java.util.*;
import java.util.stream.Collectors;

public class Practice1 {
    public static void main(String[] args) {
        List<Student> list = Arrays.asList(
                new Student(1, "Rohit", "Mall", 30, "Male", "Mechanical Engineering", 2015, "Mumbai", 122),
                new Student(2, "Pulkit", "Singh", 56, "Male", "Computer Engineering", 2018, "Delhi", 67),
                new Student(3, "Ankit", "Patil", 25, "Female", "Mechanical Engineering", 2019, "Kerala", 164),
                new Student(4, "Satish Ray", "Malaghan", 30, "Male", "Mechanical Engineering", 2014, "Kerala", 26),
                new Student(5, "Roshan", "Mukd", 23, "Male", "Biotech Engineering", 2022, "Mumbai", 12),
                new Student(6, "Chetan", "Star", 24, "Male", "Mechanical Engineering", 2023, "Karnataka", 90),
                new Student(7, "Arun", "Vittal", 26, "Male", "Electronics Engineering", 2014, "Karnataka", 324),
                new Student(8, "Nam", "Dev", 31, "Male", "Computer Engineering", 2014, "Karnataka", 433),
                new Student(9, "Sonu", "Shankar", 27, "Female", "Computer Engineering", 2018, "Karnataka", 7),
                new Student(10, "Shubham", "Pandey", 26, "Male", "Instrumentation Engineering", 2017, "Mumbai", 98));

        //Find list of students whose first name starts with alphabet A
        System.out.println("Original list:"+list);
        List<Student> firstNameStartsA = list.stream().filter(student -> student.getFirstName().startsWith("A")).collect(Collectors.toList());

        System.out.println("Starts A list:"+firstNameStartsA);

        //Group The Student By Department Names
        Map<String, List<Student>> groupByDept = list.stream().collect(Collectors.groupingBy(Student::getDepartmantName));
        System.out.println("Dept group:"+groupByDept);

        //total count of student using stream
        long count = list.stream().count();
        System.out.println("Count:"+count);

        //Max age
        int age = list.stream().max(Comparator.comparing(Student::getAge)).get().getAge();
        System.out.println("Max Age:"+age);

        //Find all department names
        List<String> distinctDepts = list.stream().map(student -> student.getDepartmantName()).distinct().collect(Collectors.toList());
        System.out.println("Departments:"+distinctDepts);

        //Find the count of student in each department
        Map<String, Long> deptWiseCount = list.stream().collect(Collectors.groupingBy(Student::getDepartmantName, Collectors.counting()));
        System.out.println("Dept wise count:"+deptWiseCount);

        //Find the list of students whose age is less than 30
        List<Student> stdList = list.stream().filter(student -> student.getAge() < 30).collect(Collectors.toList());
        System.out.println("Age less than 30:"+stdList);

        //Find the list of students whose rank is in between 50 and 100
        List<Student> rankList = list.stream().filter(student -> student.getRank() > 50 && student.getRank() < 100).collect(Collectors.toList());
        System.out.println("Rank list:"+rankList);

        //Find the average age of male and female students
        double avgAgeMale = list.stream().filter(student -> student.getGender().equals("Male")).mapToInt(student -> student.getAge()).average().getAsDouble();
        System.out.println("Male average age:"+avgAgeMale);
        double avgAgeFemale = list.stream().filter(student -> student.getGender().equals("Female")).mapToInt(student -> student.getAge()).average().getAsDouble();
        System.out.println("Female average age:"+avgAgeFemale);

        Map<String, Double> avgAgeMap = list.stream().collect(Collectors.groupingBy(Student::getGender, Collectors.averagingDouble(Student::getAge)));
        System.out.println("Avg age map:"+avgAgeMap);

        //Find the department who is having maximum number of students
        String deptHavingMaxStudents = list.stream().collect(Collectors.groupingBy(Student::getDepartmantName, Collectors.counting())).entrySet().stream().max(Comparator.comparing(Map.Entry::getValue)).get().getKey();
        System.out.println("Dept having max students:"+deptHavingMaxStudents);

        //Find the Students who stay in Delhi and sort them by their names
        List<Student> delhiStudents = list.stream().filter(student -> student.getCity().equals("Karnataka")).sorted(Comparator.comparing(Student::getFirstName)).collect(Collectors.toList());
        System.out.println("Delhi students:"+delhiStudents);

        //Find the average rank in all departments
        Map<String, Double> avgRankInAllDepts = list.stream().collect(Collectors.groupingBy(Student::getDepartmantName, Collectors.averagingInt(Student::getRank)));
        System.out.println("Average rank in all depts:"+avgRankInAllDepts);

        //Find the highest rank in each department
        Map<String, Optional<Student>> highestRankDept = list.stream().collect(Collectors.groupingBy(Student::getDepartmantName, Collectors.minBy(Comparator.comparing(Student::getRank))));
        System.out.println("highest rank by dept:"+highestRankDept);

        //Find the list of students and sort them by their rank
        List<Student> listByRank = list.stream().sorted(Comparator.comparing(Student::getRank)).collect(Collectors.toList());
        System.out.println("listByRank:"+listByRank);

        //Find the student who has second rank
        Student secondRank = list.stream().sorted(Comparator.comparing(Student::getRank)).skip(1).findFirst().get();
        System.out.println("secondRank:"+secondRank);

    }
}
