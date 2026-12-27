# static과 final

`static`은 필드를 모든 인스턴스가 공유할지 결정합니다. `final`은 변수에 값을 한 번 할당한 뒤 다시 대입할 수 없게 합니다.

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

## 직접 해보기

첫 번째 카운터를 한도까지 증가시킨 뒤 한 번 더 호출해 보세요. 예외가 발생하는 줄과 그 직전의 `count`, `total` 값을 확인하세요.
