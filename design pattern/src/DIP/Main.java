package DIP;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//         Notificationservice email=new Notificationservice(new Emailservice());
//            email.senmsg();
//
//        Notificationservice msg=new Notificationservice(new Messageservice());
//        msg.senmsg();
        List<String> strings = Arrays.asList("apple", "banana", "orange",
                "grape", "kiwi");

        String longestString = strings.stream()
                .max(Comparator.comparing(String::length))
                .orElse(null);
        System.out.println(longestString);

        List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 5, 6, 4, 7, 8, 9, 9);

// Count the occurrences of each number
       List<Integer> frequencyMap = numbers.stream()
                .collect(Collectors
                        .groupingBy(Function.identity(), Collectors.counting())
                ).entrySet().stream().filter(s->s.getValue()>1).map(Map.Entry::getKey
                ).toList();
        System.out.println(frequencyMap);

    }
}