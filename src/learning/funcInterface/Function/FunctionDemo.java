package learning.funcInterface.Function;

import java.util.function.Function;

public class FunctionDemo {
    public static void main(String[] args) {
        // input String and get Integer
        Function<String , Integer> getLength = new ToLength() ;
        int length  = getLength.apply("Lor Vengroth");
        System.out.println(length);

        // Lamda expression
        Function<String , Integer> getLength2 = name -> name.length();
        System.out.println(getLength2.apply("Hello HaoXing"));

        // input String and get Char
        Function<String , Character> firstChar = text -> text.charAt(0);
        System.out.println(firstChar.apply("IsYou"));

        // input Integer and get Integer
        Function<Integer , Integer> power = n -> n*n ;
        System.out.println(power.apply(10));

    }
}
