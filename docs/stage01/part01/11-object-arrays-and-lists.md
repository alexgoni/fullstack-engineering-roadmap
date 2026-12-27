# 객체 배열과 객체 리스트

같은 상품을 검색 결과와 장바구니에 표시한다고 해 봅시다. 한쪽에서 상품 이름을 고쳤을 때 다른 쪽에도 반영될지는 두 목록이 같은 상품 객체를 가리키는지에 달려 있습니다. 수정 전 이름을 주문 내역에 남겨야 한다면 그 시점의 값을 따로 보관해야 합니다.

## 요소 수와 객체 수

`new Counter[2]`는 참조를 담을 두 칸을 만들고 각 칸을 `null`로 초기화합니다. 빈 `ArrayList`는 요소가 0개이고 `add()`를 호출할 때마다 하나씩 늘어납니다. 배열의 길이와 리스트의 크기는 서로 다른 객체가 몇 개인지 알려 주지 않습니다.

객체를 배열에 대입하거나 리스트에 추가할 때 복사되는 값은 객체를 가리키는 **참조**입니다. 한 객체를 두 번 추가하면 서로 다른 두 위치에서 같은 객체를 꺼내게 됩니다. TypeScript에서 같은 객체를 배열에 두 번 `push`했을 때와 같습니다.

## 객체 변경과 참조 교체

- **객체의 필드를 변경하면** 같은 객체를 가리키는 모든 곳에서 변경된 값을 읽습니다.
- **한 칸에 다른 객체나 `null`을 대입하면** 그 칸이 가리키는 대상만 바뀝니다. 다른 칸에 저장된 참조는 그대로 남습니다.

두 참조가 같은 객체를 가리키는지는 `==`로 확인합니다. 내용이 같아도 별개로 만든 두 객체라면 결과는 `false`입니다. 예를 들어 `new String("java")`를 두 번 호출하면 두 문자열은 `==`로 비교할 때 다르지만, 내용을 비교하는 `String.equals()`로는 같습니다.

## 실행 예제

카운터 하나를 배열과 리스트에 함께 담습니다. 리스트를 통해 값을 늘린 뒤 배열의 첫 칸을 비우면 두 변경의 차이를 확인할 수 있습니다.

```java
import java.util.ArrayList;
import java.util.List;

class Main {
    static class Counter {
        int count = 0;
    }

    public static void main(String[] args) {
        Counter[] counters = new Counter[2];
        counters[0] = new Counter();

        List<Counter> list = new ArrayList<>();
        list.add(counters[0]);
        list.add(counters[0]);

        list.get(1).count++;
        System.out.println(counters[0].count);
        System.out.println(list.get(0) == list.get(1));

        counters[0] = null;
        System.out.println(list.get(0).count);
        System.out.println(list.size());
    }
}
```

실행 결과

```text
1
true
1
2
```

`list.get(1).count++`로 늘린 값이 배열에서도 보입니다. 이후 `counters[0] = null`로 배열의 첫 칸을 비워도 리스트의 두 요소는 여전히 같은 카운터를 가리킵니다.
