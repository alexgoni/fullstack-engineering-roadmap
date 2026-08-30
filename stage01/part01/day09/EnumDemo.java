package stage01.part01.day09;

public class EnumDemo {
    public static void main(String[] args) {
        BookStatus status = BookStatus.AVAILABLE;

        System.out.println("status = " + status);

        if (status == BookStatus.AVAILABLE) {
            System.out.println("book can be rented");
        }
    }
}
