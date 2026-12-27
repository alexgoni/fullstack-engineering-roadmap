# 메서드와 캡슐화

쿠폰을 주문 화면과 결제 화면에서 모두 사용할 수 있습니다. 두 화면이 각각 중복 사용을 검사하면 새 화면을 추가할 때마다 같은 검사를 기억해야 합니다. 한 곳이라도 검사를 빠뜨리면 이미 사용한 쿠폰을 다시 쓸 수 있습니다.

## 상태를 바꾸는 규칙의 위치

캡슐화는 객체가 자신의 상태를 관리하고 외부에 허용할 동작을 정하는 방식입니다. 생성자가 처음 만들어진 객체의 상태를 검사한다면, 메서드는 이후의 변경이 규칙을 지키도록 합니다.

쿠폰의 사용 여부를 `private` 필드로 두면 외부에서 직접 값을 덮어쓸 수 없습니다. 이때 어떤 메서드를 공개하는지도 중요합니다. 임의의 값을 받는 `setUsed(boolean)`을 열어 두면 사용한 쿠폰을 다시 미사용 상태로 돌릴 수 있습니다.

호출자에게 필요한 동작은 사용 여부를 **조회**하는 일과 쿠폰을 **사용**하는 일입니다. 조회는 상태를 그대로 두고, 사용 요청은 쿠폰이 아직 유효할 때만 상태를 바꿉니다.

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

첫 호출에서 `redeem()`은 `used`를 `true`로 바꿉니다. 같은 쿠폰에 다시 호출하면 값을 변경하기 전에 `IllegalStateException`을 던집니다.
