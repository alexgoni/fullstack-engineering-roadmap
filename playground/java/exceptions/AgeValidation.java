package playground.java.exceptions;

public class AgeValidation {
    static void main() {
        try {
            validateAge(1000);
            System.out.println("유효한 나이입니다.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    static void validateAge(int age) {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("유효하지 않은 나이입니다.");
        }
    }
}
