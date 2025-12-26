package learning.funcInterface.Function;

import java.util.function.Function;

public class ToLength implements Function<String , Integer> {
    @Override
    public Integer apply(String s) {
        return s.length();
    }
}
