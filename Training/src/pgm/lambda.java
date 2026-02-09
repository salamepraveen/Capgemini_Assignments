package pgm;
import java.util.*;
@FunctionalInterface
interface Math {
    int operate(int a, int b);
}

@FunctionalInterface
interface check{
	void removeIf(int li);
}

public class lambda {

    public static void main(String[] args) {

        Math res = (a, b) -> a + b;

        System.out.println(res.operate(5, 10));
        Math ans=(a, b) -> a-b;
        
        System.out.println(ans.operate(5, 3));
        
        

        ArrayList<Integer> li = new ArrayList<>(Arrays.asList(1, -2, 3, -4, 5, -6));
        li.removeIf(n -> n < 0);
        System.out.println(li);
    }
}
