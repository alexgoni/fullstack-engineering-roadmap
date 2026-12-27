# 메서드와 캡슐화

## 이미 사용한 쿠폰을 다시 쓰지 못하게 하려면 어디서 검사해야 할까요?

호출하는 화면마다 사용 여부를 검사하면 한 곳만 빠뜨려도 규칙이 깨집니다. 상태를 가진 객체가 검사와 변경을 함께 맡도록 합니다.

### 실행 예제

```java
class Coupon {
    private boolean used;

    boolean isUsed() {
        return used;
    }

    void redeem() {
        if (used) {
            throw new IllegalStateException("already used");
        }
        used = true;
    }
}

Coupon coupon = new Coupon();
System.out.println(coupon.isUsed());
coupon.redeem();
System.out.println(coupon.isUsed());
```

실행 결과

```text
false
true
```

`isUsed()`는 값을 읽고 `redeem()`은 조건을 확인한 뒤 상태를 바꿉니다. `setUsed(false)` 같은 메서드를 무조건 열어 두면 사용 기록을 임의로 되돌릴 수 있습니다.

| 문제                           | 예외                       |
| ------------------------------ | -------------------------- |
| 생성자에 유효하지 않은 값 전달 | `IllegalArgumentException` |
| 이미 사용한 쿠폰에 사용 요청   | `IllegalStateException`    |

[Book의 대여 로직](../../../projects/bookrental/Book.java)에서도 상태 확인과 변경이 한 메서드 안에 있습니다.

## 직접 해보기

쿠폰 두 장을 만들어 첫 번째 쿠폰만 사용해 보세요. 두 번째 쿠폰의 상태를 확인한 뒤 첫 번째 쿠폰에 같은 요청을 반복해 보세요.
