package learning.funcInterface.Predicate;

import java.util.function.Predicate;
// return type is boolean

public class PredicateDemo {
    public static void main(String[] args) {

        Predicate<String> containA = text -> text.contains("A");
        // return true because HelloAlla is contain A
        System.out.println(containA.test("HelloAlla"));
        // return false because HelloBro not contain A
        System.out.println(containA.test("HelloBro"));
    }
}
