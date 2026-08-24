package stage01.part01.day02;

public class TypeCastingPractice {
    public static void main(String[] args) {
        int count = 10;
        long longCount = count;
        double doubleCount = count;

        System.out.println("int count = " + count);
        System.out.println("long longCount = " + longCount);
        System.out.println("double doubleCount = " + doubleCount);

        double price = 10.9;
        int roundedDownPrice = (int) price;

        System.out.println("double price = " + price);
        System.out.println("int roundedDownPrice = " + roundedDownPrice);
    }
}
