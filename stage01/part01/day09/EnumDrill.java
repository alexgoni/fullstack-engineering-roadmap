package stage01.part01.day09;

public class EnumDrill {
    public static void main(String[] args) {
        BookStatus status = BookStatus.AVAILABLE;

        switch (status) {
            case AVAILABLE:
                System.out.println("can be rented");
                break;
            case RENTED:
                System.out.println("already rented");
                break;
            case LOST:
                System.out.println("lost");
                break;
        }
    }
}
