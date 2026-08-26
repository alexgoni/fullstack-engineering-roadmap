package stage01.part01.day06;

public class ArrayDemo {
    public static void main(String[] args) {
        String[] names = {"Java", "Spring", "Database"};

        System.out.println("first name = " + names[0]);
        System.out.println("length = " + names.length);

        for (int i = 0; i < names.length; i++) {
            System.out.println(i + ": " + names[i]);
        }
    }
}
