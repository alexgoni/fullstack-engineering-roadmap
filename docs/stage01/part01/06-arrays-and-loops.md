# 배열과 반복문

## 반복문에서 인덱스가 필요한 순간은 언제일까요?

배열을 만들면 길이가 고정됩니다. 요소를 읽기만 할 때는 TypeScript의 `for...of`와 비슷한 향상된 `for`문을 쓸 수 있습니다. 위치에 따라 원소를 교체할 때는 인덱스를 사용합니다.

### 실행 예제

```java
int[] scores = {90, 80, 100};
for (int i = 0; i < scores.length; i++) {
    System.out.println(i + " -> " + scores[i]);
}

int total = 0;
for (int score : scores) {
    total += score;
}
System.out.println((double) total / scores.length);
```

실행 결과

```text
0 -> 90
1 -> 80
2 -> 100
90.0
```

배열의 길이는 `length` 필드로 읽습니다. 길이가 3이면 마지막 인덱스는 2입니다. `i <= scores.length`라고 쓰면 마지막 반복에서 존재하지 않는 원소에 접근해 `ArrayIndexOutOfBoundsException`이 발생합니다.

`for (int score : scores)`에서 `score`는 현재 원소의 값을 복사한 지역 변수입니다. 이 변수에 새 숫자를 대입해도 배열에는 반영되지 않습니다. 원소 수를 바꿔야 할 때는 [가변 목록](10-lists-and-generics.md)을 사용합니다.

## 직접 해보기

두 번째 점수에만 1점을 더하고 평균을 다시 구해 보세요. 배열이 비어 있다면 평균을 어떻게 처리할지도 정해 보세요.
