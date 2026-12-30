# 인터페이스와 다형성

`List<String> names = new ArrayList<>();`에서 목록에 이름을 추가하고 순서대로 읽는 코드는 `ArrayList`가 내부에 값을 어떻게 저장하는지 알 필요가 없습니다. `List`가 제공하는 동작만 사용하면 구현체를 `LinkedList`로 바꿔도 같은 코드로 목록을 다룰 수 있습니다.

**인터페이스**는 호출자가 어떤 동작을 기대할 수 있는지 정의하는 타입입니다. 여러 클래스가 같은 인터페이스를 구현하면 호출자는 각 클래스의 구현 방식을 몰라도 공통된 동작을 요청할 수 있습니다.

## 인터페이스 선언과 구현

클래스는 `implements`로 구현할 인터페이스를 지정합니다. 한 클래스가 여러 인터페이스를 구현할 수 있으므로 모든 동물의 공통 동작과 일부 동물만 할 수 있는 동작을 구분할 수 있습니다.

```java
interface Animal {
    void speak();
}

interface Flyable {
    void fly();
}

class Bird implements Animal, Flyable {
    @Override
    public void speak() {
        System.out.println("짹짹");
    }

    @Override
    public void fly() {
        System.out.println("날아간다");
    }
}
```

인터페이스의 `void speak();`는 `public abstract void speak();`와 같습니다. 구현 클래스는 접근 범위를 좁힐 수 없으므로 `public`을 명시합니다. `@Override`는 생략할 수 있지만, 붙여 두면 컴파일러가 해당 메서드가 실제로 상위 타입의 메서드를 구현하거나 재정의하는지 검사합니다.

## 구조적 타이핑과 명목적 타이핑

TypeScript는 **구조적 타이핑(Structural Typing)**을 사용합니다. 객체가 인터페이스에서 요구하는 멤버를 호환되는 타입으로 갖추고 있는지 확인합니다. 위 예제에서 `Animal`이 요구하는 동작은 `speak()` 하나이므로, TypeScript에서는 `Bird`가 `implements Animal`을 생략해도 `Bird` 객체를 `Animal` 타입의 변수에 대입할 수 있습니다.

Java는 **명목적 타이핑(Nominal Typing)**을 사용합니다. 컴파일러는 타입 선언에 명시된 구현·상속 관계를 확인합니다. 위 코드에서 `Bird`가 `Flyable`만 구현하도록 바꾸면 `speak()`가 그대로 있어도 `Animal animal = new Bird();`는 컴파일되지 않습니다. 부모 클래스가 이미 `Animal`을 구현했다면 자식 클래스는 그 관계를 물려받습니다.

## instanceof와 타입 패턴 매칭

목록에서 날 수 있는 동물에만 `fly()`를 호출하려면 그 객체가 `Flyable`을 구현하는지 확인합니다. `instanceof Bird`로 검사하면 새로 추가한 박쥐가 `Flyable`을 구현해도 검사에서 제외됩니다.

```java
Animal animal = new Bird();
animal.speak();

if (animal instanceof Flyable flyable) {
    flyable.fly();
}
```

`Flyable flyable`은 타입 패턴입니다. 검사에 성공하면 새 변수 `flyable`이 기존 `animal`과 같은 객체를 가리킵니다.

## default 메서드와 충돌

여러 구현체가 공통으로 사용할 동작은 인터페이스에 `default` 메서드로 정의할 수 있습니다. 예를 들어 `Animal`에 다음 메서드를 추가하면 기존 구현체는 기본 동작을 물려받고, 다른 동작이 필요한 클래스만 재정의하면 됩니다.

```java
default void sleep() {
    System.out.println("잠을 잔다");
}
```

서로 상속 관계가 없는 `Animal`과 `Flyable`이 모두 `sleep()`의 기본 구현을 제공하면 `Bird`에서 충돌이 발생합니다. `implements`에 쓴 순서로 우선순위가 정해지지 않으므로 `Bird`가 직접 `sleep()`을 재정의해야 합니다. 새 동작을 작성하거나 아래처럼 사용할 기본 구현을 선택할 수 있습니다.

```java
@Override
public void sleep() {
    Animal.super.sleep();
}
```
