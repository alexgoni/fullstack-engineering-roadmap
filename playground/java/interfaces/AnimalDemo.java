package playground.java.interfaces;

import java.util.ArrayList;
import java.util.List;

public class AnimalDemo {
    static void main() {
        List<Animal> animals = new ArrayList<>();
        animals.add(new Dog());
        animals.add(new Cat());
        animals.add(new Bird());

        for (Animal animal : animals) {
            animal.speak();
            animal.sleep();

            if (animal instanceof Flyable flyable) {
                flyable.fly();
            }
        }
    }
}
