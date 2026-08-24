package stage01.part01.day02;

public class OperatorPractice {
    public static void main(String[] args) {
        int first = 10;
        int second = 3;

        System.out.println("first + second = " + (first + second));
        System.out.println("first - second = " + (first - second));
        System.out.println("first * second = " + (first * second));
        System.out.println("first / second = " + (first / second));
        System.out.println("first % second = " + (first % second));

        int age = 20;
        boolean adult = age >= 20;
        boolean verified = true;

        System.out.println("age >= 20: " + adult);
        System.out.println("adult && verified: " + (adult && verified));
        System.out.println("adult || verified: " + (adult || verified));
        System.out.println("!adult: " + !adult);
    }
}
