package playground.java.exceptions;

public class NumberParsing {
    static void main() {
        String input = "123";

        try {
            int number = Integer.parseInt(input);
            System.out.println(number);
            return;
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("프로그램 종료");
        }

        System.out.println("main 종료");
    }
}
