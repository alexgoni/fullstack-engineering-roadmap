package stage01.part01.day02;

public class PrimitiveTypes {
    public static void main(String[] args) {
        byte smallNumber = 100;
        short shortNumber = 30_000;
        int defaultNumber = 2_000_000_000;
        long largeNumber = 3_000_000_000L;

        float floatNumber = 3.14F;
        double doubleNumber = 3.141592;

        char grade = 'A';
        boolean active = true;

        System.out.println("byte = " + smallNumber);
        System.out.println("short = " + shortNumber);
        System.out.println("int = " + defaultNumber);
        System.out.println("long = " + largeNumber);
        System.out.println("float = " + floatNumber);
        System.out.println("double = " + doubleNumber);
        System.out.println("char = " + grade);
        System.out.println("boolean = " + active);
    }
}
