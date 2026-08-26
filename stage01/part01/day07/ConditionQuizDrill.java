package stage01.part01.day07;

public class ConditionQuizDrill {
    public static void main(String[] args) {
        boolean weekend = true;
        boolean holiday = false;

        if (weekend || holiday) {
            System.out.println("rest day");
        } else {
            System.out.println("work day");
        }
    }
}
