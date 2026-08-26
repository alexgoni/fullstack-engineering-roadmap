# Day 06 - Arrays and Loops

Day 06의 목표는 여러 값을 하나의 변수로 다루는 배열과, 배열을 읽는 반복문을 익히는 것입니다.

## Learning Goals

- 배열이 같은 타입의 값을 여러 개 담는 구조라는 것을 이해한다.
- 배열 index가 `0`부터 시작한다는 것을 이해한다.
- 배열의 길이를 `length`로 읽을 수 있다.
- `for`와 `for-each` 반복문의 차이를 이해한다.

## Concepts

### Array

배열은 같은 타입의 값을 여러 개 담는 자료 구조입니다.

```java
String[] names = {"Java", "Spring", "Database"};
```

위 코드는 `String` 값 여러 개를 담는 배열을 만듭니다.

### Array Object and `[]` Syntax

Java 배열은 primitive value가 아니라 객체입니다. 하지만 일반 class 객체와는 생성 문법이 다릅니다.

일반 객체는 class의 constructor를 호출해서 만듭니다.

```java
Book book = new Book("Clean Code", "Robert C. Martin");
```

배열 객체는 배열 전용 문법으로 만듭니다.

```java
String[] names = new String[3];
```

위 코드는 `String` 객체 3개를 만드는 것이 아니라, `String` 값을 담을 수 있는 칸 3개짜리 배열 객체 하나를 만드는 코드입니다.

```text
names[0] = null
names[1] = null
names[2] = null
```

`[]`는 배열과 관련된 문법에서 사용됩니다.

```java
String[] names     // String 배열 타입
new String[3]      // 길이 3짜리 String 배열 객체 생성
names[0]           // 배열의 0번 index 접근
```

배열도 객체이기 때문에 배열 변수는 배열 객체를 가리키는 참조를 가집니다. 하지만 `String`과 `String[]`은 서로 다른 타입입니다.

```java
String language = "Java";       // OK
String[] languages = "Java";    // compile error
String[] names = {"Java"};      // OK
```

정리하면 일반 객체와 배열 객체의 생성은 이렇게 구분합니다.

```text
new Book(...)    = Book 객체 생성
new String[3]    = String을 담는 길이 3짜리 배열 객체 생성
new int[3]       = int를 담는 길이 3짜리 배열 객체 생성
```

### Index

배열의 각 값은 index로 접근합니다. Java 배열의 index는 `0`부터 시작합니다.

```java
names[0]
names[1]
names[2]
```

`names[0]`은 첫 번째 값입니다.

### Length

배열의 길이는 `length`로 확인합니다.

```java
names.length
```

`length`는 method가 아니라 field이기 때문에 괄호를 붙이지 않습니다.

### For Loop

일반 `for`문은 index가 필요할 때 자주 사용합니다.

```java
for (int i = 0; i < names.length; i++) {
    System.out.println(names[i]);
}
```

### For-Each Loop

`for-each`문은 배열의 값을 처음부터 끝까지 하나씩 읽을 때 사용합니다.

```java
for (int score : scores) {
    total += score;
}
```

index가 필요 없다면 `for-each`가 더 읽기 쉽습니다.

## Exercises

### 1. ArrayTypingDrill

`ArrayTypingDrill.java` 파일을 열고 아래 순서대로 직접 타이핑합니다.

처음 파일은 이 상태에서 시작합니다.

```java
package stage01.part01.day06;

public class ArrayTypingDrill {
    public static void main(String[] args) {

    }
}
```

#### Step 1. String 배열 만들기

`main` method 안에 직접 입력합니다.

```java
String[] languages = {"Java", "JavaScript", "SQL"};
```

실행하지 말고 먼저 눈으로 읽어봅니다.

```text
String[] = String 값을 여러 개 담는 배열
languages = 배열 변수 이름
{"Java", "JavaScript", "SQL"} = 배열에 들어갈 값
```

#### Step 2. 첫 번째 값 출력하기

바로 아래에 직접 입력하고 실행합니다.

```java
System.out.println(languages[0]);
```

예상 출력:

```text
Java
```

#### Step 3. 다른 타입 배열 만들기

`String[]` 아래에 직접 입력합니다.

```java
int[] scores = {90, 85, 100};
boolean[] completed = {true, false, true};
```

그리고 값을 하나씩 출력합니다.

```java
System.out.println(scores[1]);
System.out.println(completed[2]);
```

예상 출력:

```text
85
true
```

#### Step 4. 배열 값 바꾸기

출력 코드 아래에 직접 입력합니다.

```java
languages[1] = "TypeScript";
scores[0] = 95;
completed[1] = true;
```

그리고 바뀐 값을 출력합니다.

```java
System.out.println(languages[1]);
System.out.println(scores[0]);
System.out.println(completed[1]);
```

예상 출력:

```text
TypeScript
95
true
```

#### Step 5. 일부러 틀려보기

아래 코드를 잠깐 입력해서 IntelliJ의 에러를 확인합니다.

```java
languages[0] = 100;
```

`languages`는 `String[]`이기 때문에 숫자 값을 넣을 수 없습니다. 에러를 확인한 뒤 이 줄은 다시 삭제합니다.

아래 코드도 잠깐 입력해봅니다.

```java
languages.push("Spring");
```

Java 배열에는 JavaScript 배열의 `push()` 같은 method가 없습니다. 에러를 확인한 뒤 이 줄도 다시 삭제합니다.

### 2. ArrayDemo

문자열 배열을 만들고 index와 `length`를 확인합니다.

### 3. ForEachDemo

숫자 배열의 합계와 평균을 구합니다.

## Checklist

- [x] 배열은 같은 타입의 값을 여러 개 담는 구조라는 것을 설명할 수 있다.
- [x] 배열 index가 `0`부터 시작한다는 것을 설명할 수 있다.
- [x] `array.length`와 method 호출의 차이를 구분할 수 있다.
- [x] `for`와 `for-each`를 상황에 따라 구분할 수 있다.

## Questions

- `names[0]`이 첫 번째 값인 이유는 무엇일까?
- `names.length`에 괄호를 붙이지 않는 이유는 무엇일까?
- `for`문과 `for-each`문은 각각 언제 쓰는 게 자연스러울까?

## Answers

### 1. Java 배열이 JavaScript 배열과 다른 점

Java 배열은 같은 타입의 값만 담을 수 있고, 한 번 만들어지면 길이가 고정됩니다.

JavaScript 배열은 여러 타입의 값을 섞어 담을 수 있고, `push()` 같은 method로 길이를 늘릴 수 있습니다.

### 2. `languages.length`에 괄호를 붙이지 않는 이유

Java에서 `()`는 method를 실행한다는 의미입니다. 배열의 `length`는 method가 아니라 배열 객체가 가지고 있는 field이기 때문에 괄호 없이 읽습니다.

```java
languages.length
```

나중에 배우는 다른 타입은 길이나 크기를 method로 읽기도 합니다.

```java
name.length();  // String
list.size();    // List
```

### 3. `for`문과 `for-each`문을 쓰는 상황

index가 필요하면 일반 `for`문을 쓰는 것이 자연스럽습니다.

```java
for (int i = 0; i < languages.length; i++) {
    System.out.println(i + ": " + languages[i]);
}
```

index가 필요 없고 값만 순서대로 읽으면 된다면 `for-each`문이 더 읽기 쉽습니다.

```java
for (String language : languages) {
    System.out.println(language);
}
```

### 4. `ArrayIndexOutOfBoundsException`이 발생하는 경우

배열에 존재하지 않는 index에 접근하려고 할 때 발생합니다.

```java
String[] languages = {"Java", "TypeScript", "SQL"};

System.out.println(languages[3]); // runtime error
```

배열의 길이는 3이지만 사용할 수 있는 index는 `0`, `1`, `2`뿐입니다.
