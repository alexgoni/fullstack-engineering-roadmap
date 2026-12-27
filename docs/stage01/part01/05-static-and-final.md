# static과 final

## 사용자별 횟수와 전체 횟수를 어떻게 구분할까요?

`static`은 필드가 클래스에 속한다는 뜻입니다. `final`은 한 번 할당한 변수에 다른 값을 대입할 수 없다는 뜻입니다. 두 키워드는 서로 다른 결정을 표현합니다.

### 실행 예제

```java
class Counter {
    static final int LIMIT = 3;
    static int total;
    int count;

    void increase() {
        if (count >= LIMIT) {
            throw new IllegalStateException("limit reached");
        }
        count++;
        total++;
    }
}

Counter first = new Counter();
Counter second = new Counter();
first.increase();
first.increase();
second.increase();
System.out.println(first.count);
System.out.println(second.count);
System.out.println(Counter.total);
```

실행 결과

```text
2
1
3
```

`count`는 객체마다 따로 저장되고 `Counter.total`은 한 번의 실행에서 두 객체가 공유합니다. 전체 합계가 3이어도 첫 번째 객체의 횟수는 아직 2입니다.

TypeScript의 `static readonly`와 비슷하게 `static final`은 공유하면서 재할당을 막습니다. 참조 변수에 `final`을 붙여도 참조하는 객체 내부까지 불변이 되지는 않습니다.

`public static void main(String[] args)`는 정적 메서드이므로 클래스의 인스턴스 없이 호출됩니다. 예제처럼 인스턴스 필드를 읽으려면 어떤 객체인지 지정해야 합니다.

## 직접 해보기

첫 번째 카운터가 한도에 도달하도록 호출한 뒤 두 번째 카운터도 증가시켜 보세요. 예외가 발생하는 시점과 전체 합계를 예측하세요.
