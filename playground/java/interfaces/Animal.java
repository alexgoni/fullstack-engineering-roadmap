package playground.java.interfaces;

public interface Animal {
    void speak();

    default void sleep() {
        System.out.println("잠을 잔다");
    }
}
