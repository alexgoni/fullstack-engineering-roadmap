package stage01.part01.day05;

public class StaticDemo {
    public static void main(String[] args) {
        Counter first = new Counter();
        Counter second = new Counter();

        first.increase();
        first.increase();
        first.increase();
        second.increase();

        System.out.println("first count = " + first.getCount());
        System.out.println("second count = " + second.getCount());
        System.out.println("total count = " + Counter.getTotalCount());
    }
}
