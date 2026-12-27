# Java Declaration Syntax

Java 선언부는 대체로 `modifier`, `type`, `name`, `parameter`, `body`의 조합으로 읽습니다.

## File Structure

Java 파일 하나의 큰 순서는 보통 다음과 같습니다.

```java
package ...;

import ...;

public class ClassName {
    field
    constructor
    method
}
```

공식 문법상 일반 compilation unit은 다음 순서를 가집니다.

```text
package declaration
import declarations
top-level class or interface declarations
```

## Type Declarations

`class`, `enum`, `interface`, `record`는 모두 타입을 선언하는 문법입니다.

```java
public class Book {
}
```

```text
modifier class TypeName body
```

```java
public enum BookStatus {
    AVAILABLE,
    RENTED,
    LOST
}
```

```text
modifier enum TypeName enumBody
```

```java
public interface Rentable {
}
```

```text
modifier interface TypeName body
```

분해하면 다음과 같습니다.

```text
public      = modifier
class/enum/interface/record = type declaration keyword
BookStatus  = type name
body        = 선언 내용
```

## Field Declarations

field는 class 안에 선언되는 값입니다.

```java
private static final int MAX_COUNT = 3;
```

```text
modifier type variableName = initialValue;
```

분해하면 다음과 같습니다.

```text
private static final = modifiers
int                  = type
MAX_COUNT            = variable name
3                    = initial value
```

field modifier는 보통 다음 순서로 씁니다.

```text
public/protected/private
static
final
transient
volatile
```

그래서 상수 field는 보통 이렇게 씁니다.

```java
private static final int MAX_COUNT = 3;
```

## Method Declarations

method는 실행할 수 있는 코드를 선언합니다.

```java
public static void main(String[] args) {
}
```

기본 순서는 다음과 같습니다.

```text
modifier returnType methodName(parameterList) body
```

분해하면 다음과 같습니다.

```text
public static = method modifiers
void          = return type
main          = method name
String[] args = parameter
{}            = method body
```

method modifier는 보통 다음 순서로 씁니다.

```text
public/protected/private
abstract
static
final
synchronized
native
strictfp
```

`public`과 `static`은 둘 다 modifier라서 순서를 바꿔도 컴파일될 수 있습니다.

```java
static public void main(String[] args) {
}
```

하지만 관례적으로는 다음 순서를 씁니다.

```java
public static void main(String[] args) {
}
```

## Constructor Declarations

constructor는 객체를 만들 때 실행되는 특별한 선언입니다.

```java
public Book(String title) {
    this.title = title;
}
```

constructor는 method와 비슷하게 생겼지만 return type이 없습니다.

```text
modifier ClassName(parameterList) body
```

분해하면 다음과 같습니다.

```text
public       = constructor modifier
Book         = constructor name
String title = parameter
{}           = constructor body
```

constructor 이름은 class 이름과 같아야 합니다.

```java
public Book(String title) {
}
```

constructor에는 `void`, `static`, `final`을 붙이지 않습니다.

## Parameter Declarations

parameter는 method나 constructor가 받는 값입니다.

```java
String[] args
int score
BookStatus status
```

기본 순서는 다음과 같습니다.

```text
type parameterName
```

`final`을 붙일 수도 있습니다.

```java
public void print(final String message) {
}
```

이 경우 `message` parameter에 다른 값을 다시 대입할 수 없습니다.

## Local Variable Declarations

local variable은 method나 block 안에서 선언되는 변수입니다.

```java
int score = 87;
String name = "Java";
BookStatus status = BookStatus.AVAILABLE;
```

기본 순서는 다음과 같습니다.

```text
modifier type variableName = value;
```

local variable의 modifier는 보통 `final` 정도만 사용합니다.

```java
final int max = 10;
```

Java 10 이후에는 local variable에서 `var`를 사용할 수 있습니다.

```java
var name = "Java";
```

`var`는 타입을 없애는 문법이 아니라, 컴파일러가 오른쪽 값을 보고 타입을 추론하는 문법입니다.

```text
var name = "Java";
```

위 코드는 컴파일러가 `name`의 타입을 `String`으로 판단합니다.

## Summary

```text
file       = package -> import -> type declarations
type       = modifier + class/enum/interface/record + name + body
field      = modifier + type + variableName + initialValue
method     = modifier + returnType + methodName + parameterList + body
constructor = modifier + ClassName + parameterList + body
parameter  = type + name
local var  = final? + type/var + name + initialValue
```

modifier끼리의 순서는 일부 바꿔도 컴파일되는 경우가 있지만, Java에서는 공식 문법에 나온 순서를 따르는 것이 관례입니다.
