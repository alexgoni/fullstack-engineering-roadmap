package playground.java.interfaces;

public class Bird implements Animal, Flyable{
    @Override
    public void speak() {
        System.out.println("짹짹");
    }

    @Override
    public void fly() {
        System.out.println("날아간다");
    }
}
