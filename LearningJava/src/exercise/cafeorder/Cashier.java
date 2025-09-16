package exercise.cafeorder;

// 시나리오 참고
// 1. '캐시어'는 "아메리카노"가 얼마인지 확인한다.
// 2. '캐시어'는 "아메리카노" 가격을 답변해준다.
// 3. '캐시어'는 "자신의 매상"에 돈을 더한다.
// 4. '캐시어'는 "아메리카노" 주문을 알린다.
// 5. '캐시어'는 "아메리카노 커피"를 포장한다.
// 6. '캐시어'는 "아메리카노 커피" 준비 완료를 알린다.
// 가격표
// [가격표] 아메리카노 : 5천원, 카페라떼 : 6천원, 카페모카 : 6500원, 카푸치노 : 6천원

// '캐시어'의 정보와 행동을 정의하는 클래스입니다.
public class Cashier {

    // --- 속성 (필드, 멤버 변수) ---
    // private 접근 제어자를 사용하여 외부에서 직접 접근하는 것을 막습니다. (정보 은닉)
    private long salesAmount; // 캐시어의 총 매상액

    //--- 행위 (메서드) ---

    /**
     * 커피 이름을 받아 가격을 확인하는 메서드입니다.
     * @param coffeeName 가격을 확인할 커피의 이름
     * @return 확인된 커피 가격. 메뉴에 없는 경우 0을 반환합니다.
     */
    public long checkCoffeePrice(String coffeeName) {
        long price; // 가격을 저장할 변수

        // switch-case 문을 사용하여 커피 이름에 따라 가격을 할당합니다.
        switch (coffeeName) {
            case "아메리카노":
                price = 5000;
                break;
            case "카페라떼":
                price = 6000;
                break;
            case "카페모카":
                price = 6500;
                break;
            case "카푸치노":
                price = 6000;
                break;
            default: // 메뉴에 없는 커피 이름이 들어온 경우
                price = 0;
                break;
        }
        return price; // 결정된 가격을 반환합니다.
    }

    /**
     * 손님에게 커피 가격을 안내하는 메서드입니다.
     * @param coffeeName 안내할 커피의 이름
     * @param price      안내할 커피의 가격
     */
    public void replyCoffeePrice(String coffeeName, long price){
        // 가격이 0이면 메뉴에 없는 경우이므로, 없다고 안내합니다.
        if (price == 0){
            System.out.println("캐시어 : 죄송합니다 손님. 말씀하신 메뉴 : " + coffeeName + "는 저희 가게에 없습니다.");
        }

        // 정상적인 가격이 있는 경우, 가격을 안내합니다.
        System.out.println("캐시어 : 말씀하신 커피 : " + coffeeName + " 은 가격이 " + price + "원 입니다.");
    }

    /**
     * 손님에게 받은 돈을 매상에 추가하는 메서드입니다.
     * @param money 추가할 금액
     */
    public void addAmount(long money) {
        // 현재 매상(salesAmount)에 전달받은 돈(money)을 더합니다.
        this.salesAmount += money;
    }

    /**
     * 바리스타에게 주문이 들어왔음을 알리는 메서드입니다.
     * @param coffeeName 주문받은 커피의 이름
     */
    public void sayOrder(String coffeeName) {
        System.out.println("캐시어 : 커피 " + coffeeName + " 주문이 들어왔습니다.");
    }

    /**
     * 바리스타로부터 받은 커피를 포장하는 메서드입니다.
     * @param coffee 포장할 커피 객체
     * @return 포장이 완료된 커피 객체
     */
    public Coffee wrapUpCoffee(Coffee coffee) {
        // 전달받은 coffee 객체의 beWrappedUp() 메서드를 호출하여 포장 상태로 만듭니다.
        coffee.beWrappedUp();
        // 포장된 커피 객체를 그대로 반환합니다.
        return coffee;
    }

    /**
     * 손님에게 주문한 커피가 준비되었음을 알리는 메서드입니다.
     * @param coffee 준비가 완료된 커피 객체
     */
    public void sayCoffeeReady(Coffee coffee) {
        // 전달받은 coffee 객체에서 커피 이름을 가져옵니다.
        String coffeeName = coffee.getCoffeeName();
        System.out.println("캐시어 : 주문하신 커피 " + coffeeName + " 가 준비완료 되었습니다.");
    }

    // --- Setter 메서드 ---
    /**
     * 외부에서 캐시어의 초기 매상(salesAmount)을 설정하기 위한 메서드입니다.
     * @param salesAmount 설정할 매상액
     */
    public void setSalesAmount(long salesAmount) {
        this.salesAmount = salesAmount;
    }
}
