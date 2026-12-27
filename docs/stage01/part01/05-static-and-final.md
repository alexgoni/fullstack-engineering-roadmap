# static과 final

여러 카운터의 사용 횟수를 각각 기록하면서 전체 사용 횟수도 집계하려고 합니다. 횟수를 모두 공유하면 하나를 눌러도 다른 카운터의 값까지 바뀝니다. 반대로 각자 횟수만 기록하면 전체 합계를 구할 때마다 모든 카운터를 찾아야 합니다.

## 공유 범위와 재할당

필드를 설계할 때 두 가지를 따로 결정합니다.

- **누가 값을 갖는가.** 인스턴스 필드는 객체마다 하나씩 생깁니다. `static` 필드는 클래스에 속하므로 같은 클래스의 인스턴스들이 하나의 값을 공유합니다.
- **값을 다시 대입할 수 있는가.** `final` 변수는 한 번 초기화하면 다시 대입할 수 없습니다. 참조값을 고정해도 그 객체의 내부 상태는 바뀔 수 있습니다.

전체 횟수는 모두가 공유하면서 계속 증가하므로 `static`이 적합합니다. 모든 카운터에 동일하게 적용할 고정 한도에는 `static final`을 사용합니다.

메서드도 클래스에 속할 수 있습니다. `static` 메서드는 객체 없이 호출할 수 있어 현재 객체를 뜻하는 `this`가 없습니다. 특정 카운터의 횟수를 늘리는 동작은 대상이 필요하므로 인스턴스 메서드로 둡니다.

## 실행 예제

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

| 필드                     | 의미                           | 예제 실행 후 값           |
| ------------------------ | ------------------------------ | ------------------------- |
| `count`                  | 각 카운터가 기록한 횟수        | `first`는 2, `second`는 1 |
| `total` (`static`)       | 모든 카운터의 증가 횟수 합계   | 3                         |
| `LIMIT` (`static final`) | 각 카운터에 적용하는 공통 한도 | 3                         |

한도 검사는 `count`를 기준으로 합니다. `total`이 3이어도 두 카운터 모두 아직 더 증가할 수 있습니다.
