import java.util.ArrayList;
import java.util.LinkedHashSet;

import java.util.LinkedHashSet;
public class Main {
    public static void main(String[] args) {
ArrayList<String> list1 = new ArrayList<>();
list1.add("Harry Potter");
list1.add("Game of Thrones ");
ArrayList<String> list2 = new ArrayList<>();
list2.add("Samurai without a Sword");
list2.add("Rich dad poor dad");
list2.add("Harry Potter");
        LinkedHashSet<String>set = new LinkedHashSet<>();
        set.addAll(list1);
        set.addAll(list2);
        ArrayList<String> result = new ArrayList<>(set);
        System.out.println(result);
    }
}