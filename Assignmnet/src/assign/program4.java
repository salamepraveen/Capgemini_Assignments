package assign;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class program4 {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();
        names.add("Rahul");
        names.add("Ankit");
        names.add("Suresh");
        names.add("Priya");
        names.add("Aman");

        System.out.println("Before Sorting:");
        System.out.println(names);

        
        Collections.sort(names, (s1, s2) -> s1.compareTo(s2));

        System.out.println("After Sorting:");
        System.out.println(names);
    }
}
