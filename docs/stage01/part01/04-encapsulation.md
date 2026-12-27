# 메서드와 캡슐화

쿠폰을 한 번만 쓸 수 있다면 어느 화면에서 사용하든 같은 규칙을 지켜야 합니다. 캡슐화는 객체가 자신의 상태를 관리하고 외부에는 허용된 동작을 메서드로 제공하는 방식입니다.

## 실행 예제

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

`used`를 `private`으로 선언해 외부에서 직접 변경할 수 없게 했습니다. `isUsed()`는 현재 상태를 읽고, `redeem()`은 사용 여부를 검사한 뒤 상태를 변경합니다.

호출자가 같은 쿠폰을 다시 사용하면 `redeem()`이 `IllegalStateException`을 던집니다. [도서 대여](../../../projects/bookrental/Book.java)의 `rent()`도 같은 방식으로 중복 대여를 막습니다.

## 직접 해보기

쿠폰 두 장을 만들어 첫 번째 쿠폰만 사용해 보세요. 두 번째 쿠폰의 상태를 확인한 뒤 첫 번째 쿠폰에 같은 요청을 반복해 보세요.
