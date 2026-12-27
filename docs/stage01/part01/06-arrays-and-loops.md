# 배열과 반복문

배열은 같은 타입의 요소를 정해진 개수만큼 담습니다. 위치가 필요할 때는 인덱스를 사용하고, 값만 읽을 때는 TypeScript의 `for...of`와 비슷한 향상된 `for`문을 사용할 수 있습니다.

## 실행 예제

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

첫 번째 반복문은 인덱스와 점수를 함께 출력합니다. `scores.length`가 3이므로 유효한 인덱스는 0, 1, 2입니다. 조건을 `i <= scores.length`로 바꾸면 `scores[3]`에서 `ArrayIndexOutOfBoundsException`이 발생합니다.

두 번째 반복문은 각 점수를 `total`에 더합니다. `score`는 배열에서 읽은 정수의 복사본이므로 `score`에 새 값을 대입해도 원래 점수는 바뀌지 않습니다.

## 직접 해보기

두 번째 점수에만 1점을 더하고 평균을 다시 구해 보세요. 배열이 비어 있다면 평균을 어떻게 처리할지도 정해 보세요.
