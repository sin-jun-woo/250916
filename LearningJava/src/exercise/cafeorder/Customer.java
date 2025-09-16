package exercise.cafeorder;

// 시나리오에 따른 주석:
// 1. '손님'은 '캐시어'에게 "아메리카노" 가격을 물어본다.
// 2. '손님'은 '자신의 현금' 에서 돈을 뺀다.
// 3. '손님'은 "아메리카노"를 "테이크 아웃"으로 주문한다.
// 4. '손님'은 자신의 기분이 좋아진다.

// '손님'의 정보와 행동을 정의하는 클래스입니다.
public class Customer {

    // --- 속성 (필드, 멤버 변수) ---
    // private 접근 제어자를 사용하여 외부에서 직접 접근하는 것을 막습니다. (정보 은닉)
    private long cashAmount;  // 손님이 가지고 있는 현금
    private String myFeeling; // 손님의 현재 기분 상태

    // --- 행위 (메서드) ---

    /**
     * 손님이 캐시어에게 커피 가격을 물어보는 행동을 표현하는 메서드입니다.
     * @param cashier    가격을 물어볼 대상인 캐시어 객체
     * @param coffeeName 물어볼 커피의 이름
     */
    public void askCoffee(Cashier cashier, String coffeeName) {
        System.out.println("손님 : 커피 " + coffeeName + " 얼마인가요?");
    }

    /**
     * 커피 값을 지불하기 위해 현금에서 돈을 빼는 행동을 표현하는 메서드입니다.
     * @param amount 지불할 금액
     * @return 지불한 금액(amount)을 그대로 반환합니다.
     */
    public long withDrawCash(long amount) {
        // 자신의 현금(cashAmount)에서 지불할 금액(amount)을 뺍니다.
        this.cashAmount -= amount;
        // 지불한 금액을 반환하여 캐시어에게 전달될 수 있도록 합니다.
        return amount;
    }

    /**
     * 손님이 커피를 주문하는 행동을 표현하는 메서드입니다.
     * @param coffeeName  주문할 커피의 이름
     * @param isWrappedUp 포장(테이크아웃) 여부
     */
    public void orderCoffee(String coffeeName, boolean isWrappedUp) {
        System.out.println("손님 : 커피 " + coffeeName + " 을 주문할게요." + "단, 포장 여부는 " + isWrappedUp + " 으로 부탁드려요.");
    }

    /**
     * 손님이 커피를 마시는 행동을 표현하는 메서드입니다.
     * @param coffee 마실 커피 객체
     */
    public void drinkCoffee(Coffee coffee) {
        // 전달받은 coffee 객체로부터 커피 이름을 가져옵니다.
        String coffeeName = coffee.getCoffeeName();
        System.out.println("손님 : 나는 커피 " + coffeeName + " 을 마신다.");
    }

    /**
     * 손님의 기분이 좋아지는 것을 표현하는 메서드입니다.
     * myFeeling 필드의 값을 "기분이 좋아졌다."로 변경합니다.
     */
    public void upgradeMyFeeling(){
        this.myFeeling = "기분이 좋아졌다.";
    }

    /**
     * 손님의 현재 정보(기분, 남은 현금)를 콘솔에 출력하는 메서드입니다.
     */
    public void showMyInfo() {
        System.out.printf("손님 : 지금 나의 기분은 %s 하고, 현금은 %d 있습니다.", this.myFeeling, this.cashAmount);
    }

    // --- Setter 메서드 ---

    /**
     * 외부에서 손님의 초기 현금(cashAmount)을 설정하기 위한 메서드입니다.
     * @param cashAmount 설정할 현금 액수
     */
    public void setCashAmount(long cashAmount) {
        this.cashAmount = cashAmount;
    }
}
