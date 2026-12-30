package playground.java.interfaces;

public class Cat implements Animal {
    @Override
    public void speak() {
        System.out.println("야옹");
    }

    @Override
    public void sleep() {
        System.out.println("고양이는 웅크리고 잔다");
    }
}
