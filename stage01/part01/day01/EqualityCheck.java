package stage01.part01.day01;

public class EqualityCheck {
    public static void main(String[] args) {
        int firstNumber = 10;
        int secondNumber = 10;

        String firstText = new String("java");
        String secondText = new String("java");

        System.out.println("firstNumber == secondNumber: " + (firstNumber == secondNumber));
        System.out.println("firstText == secondText: " + (firstText == secondText));
        System.out.println("firstText.equals(secondText): " + firstText.equals(secondText));
    }
}
