# 배열과 반복문

시험 점수를 각각 다른 변수에 담으면 학생이 늘 때마다 합계를 구하는 식도 길어집니다. 배열에 점수를 모으면 학생 수가 달라져도 같은 반복문으로 평균을 구할 수 있습니다.

## 위치가 필요한 작업과 값만 필요한 작업

배열은 같은 타입의 요소를 순서대로 담습니다. 만들 때 길이가 정해지고, 이후 각 칸의 값은 바꿀 수 있습니다. 첫 위치는 0이므로 길이가 `n`인 배열의 마지막 위치는 `n - 1`입니다.

몇 번째 점수인지 표시하거나 특정 칸의 값을 교체하려면 인덱스를 쓰는 `for`문이 편합니다. 합계처럼 값만 필요한 경우에는 TypeScript의 `for...of`와 비슷한 향상된 `for`문으로 각 요소를 차례로 읽습니다. 이때 인덱스의 시작점과 종료 조건을 직접 관리할 필요가 없습니다.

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
