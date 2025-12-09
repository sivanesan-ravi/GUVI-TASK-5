package solutions;

import java.util.stream.Stream;

public class Solution1 {
    //Write  a  program  using map() method,to convert a list of Strings into uppercase.If the given List is: Stream names = Stream.of("aBc","d","ef");
    public static void main(String[] args) {
        mapMethod();
    }

    //input - values
    //output - aBc , d , ef
    public static void mapMethod() {
    }

    public class Main {
        public static void main(String[] args) {
            Stream<String> names = Stream.of("aBc", "d", "ef");

            names.map(String::toUpperCase)
                    .forEach(System.out::println);
        }
    }
}