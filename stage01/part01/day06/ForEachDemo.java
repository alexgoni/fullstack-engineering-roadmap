package stage01.part01.day06;

public class ForEachDemo {
    public static void main(String[] args) {
        int[] scores = {90, 80, 100};

        int total = 0;

        for (int score : scores) {
            total += score;
        }

        double average = (double) total / scores.length;

        System.out.println("total = " + total);
        System.out.println("average = " + average);
    }
}
