package stage01.part01.day10;

import java.util.ArrayList;
import java.util.List;

public class ListDrill {
    public static void main(String[] args) {
        List<String> languages = new ArrayList<>();

        languages.add("asdf");
        languages.add("qwer");
        languages.add("zxcv");

        System.out.println(languages.get(0));
        System.out.println(languages.size());


        languages.remove("Spring");
        System.out.println(languages);

        for (String language : languages) {
            System.out.println(language);
        }
    }
}
