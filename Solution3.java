package solutions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Solution3 {
    //You are a teacher in school in your class there are 10 students , you have decided to give special gifts to those students whose names start with "A" you asked to separate those students with the help of a java program
    //Use list interface to store the student name
    //Use a lambda expression and the Stream API to filter the students

    public static void main(String[] args) {
        listInterface();
    }

    //input - students start with A
    //output - "Amit", "Rahul", "Aisha", "Priya", "Ankit
    public static void listInterface() {
    }

    public class Main {
        public static void main(String[] args) {
            List<String> students = Arrays.asList(
                    "Amit", "Rahul", "Aisha", "Priya", "Ankit",
                    "Sneha", "Aman", "Rohit", "Akshay", "Vikas"
            );

            List<String> studentsWithA = students.stream()
                    .filter(name -> name.startsWith("A"))
                    .collect(Collectors.toList());

            System.out.println("All Students: " + students);
            System.out.println("Students whose names start with 'A': " + studentsWithA);
        }
    }
}


