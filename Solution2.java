package solutions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Solution2 {
    //Write a program to check whether the Strings in the List are empty or not and print the list having non-empty strings. If the given List is: List strings = Arrays.asList("abc","","bc","efg","abed","","jkl");
    public static void main(String[] args) {
        listStrings();
    }

    //input - values
    //output - abc , bc , efg , abed , jkl
    public static void listStrings() {
    }

    public class Main {
        public static void main(String[] args) {
            List<String> strings = Arrays.asList("abc", "", "bc", "efg", "abed", "", "jkl");

            List<String> nonEmptyStrings = strings.stream()
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());

            System.out.println("Original List: " + strings);
        }
    }
}
