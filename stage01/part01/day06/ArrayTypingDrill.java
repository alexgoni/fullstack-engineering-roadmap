package stage01.part01.day06;

public class ArrayTypingDrill {
    public static void main(String[] args) {
        String[] languages = {"Java", "JavaScript", "SQL"};
        int[] scores = {90, 85, 100};

        languages[1] = "TypeScript";

        for (int i = 0; i < languages.length; i++) {
            System.out.println(languages[i]);
        }

        for (String language : languages) {
            System.out.println(language);
        }

        int total = 0;

        for (int score : scores) {
            total += score;
        }

        double average = (double)total / scores.length;

        System.out.println("total = " + total);
        System.out.println("average = " + average);
    }
}
