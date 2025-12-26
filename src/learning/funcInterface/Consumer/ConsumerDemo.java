package learning.funcInterface.Consumer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerDemo {
    public static void main(String[] args) {
        Consumer<String> print = text -> System.out.println(text);
        print.accept("Hello world");

        List<Integer> num = new ArrayList<>();
        num.add(10);
        num.add(20);
        num.add(30);
        num.add(11);
        Consumer<List<Integer>> display = list -> {
            System.out.println("------------");
            System.out.println(list);
        };
        display.accept(num);

        Consumer<Integer> evenOrOdd = num1 -> {
        if (num1 % 2 == 0 ){
            System.out.println("Even");
        }
        };

        num.forEach(evenOrOdd);



    }
}
