package stage01.part01.day10;

import java.util.ArrayList;
import java.util.List;

public class ListDemo {
    public static void main(String[] args) {
        List<String> languages = new ArrayList<>();

        languages.add("Java");
        languages.add("Spring");
        languages.add("SQL");

        System.out.println("size = " + languages.size());
        System.out.println("first = " + languages.get(0));

        languages.remove("Spring");

        for (String language : languages) {
            System.out.println(language);
        }
    }
}
