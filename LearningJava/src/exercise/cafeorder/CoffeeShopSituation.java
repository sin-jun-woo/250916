package exercise.cafeorder;

// 시나리오의 초기 설정값입니다.
// 손님 현금 : 5만원
// 매상 : 100만원
public class CoffeeShopSituation {
    /**
     * Java 애플리케이션의 실행 시작점인 main 메서드입니다.
     * 커피숍 주문 시나리오를 순서대로 실행합니다.
     * @param args 프로그램 실행 시 전달되는 인자들 (이 코드에서는 사용되지 않음)
     */
    public static void main(String[] args) {

        // --- 1. 역할에 맞는 객체(인스턴스) 생성 및 초기화 ---
        // Customer, Cashier, Barista 객체를 미리 생성합니다.

        // '손님' 객체를 생성합니다.
        Customer customer = new Customer();
        // 손님의 초기 현금을 50,000원으로 설정합니다.
        customer.setCashAmount(50_000);

        // '캐시어' 객체를 생성합니다.
        Cashier cashier = new Cashier();
        // 캐시어의 초기 매상을 1,000,000원으로 설정합니다.
        cashier.setSalesAmount(1_000_000);

        // '바리스타' 객체를 생성합니다.
        Barista barista = new Barista();

        // --- 2. 시나리오 로직 시작 ---

        // 손님이 주문할 커피 이름과 테이크아웃 여부를 변수에 저장합니다.
        String coffeeName = "아메리카노";
        boolean isTakeOut = true;

        // 손님이 캐시어에게 커피 가격을 물어봅니다.
        customer.askCoffee(cashier, coffeeName);

        // 캐시어가 메뉴판에서 해당 커피의 가격을 확인합니다.
        long price = cashier.checkCoffeePrice(coffeeName);
        // 캐시어가 손님에게 가격을 알려줍니다.
        cashier.replyCoffeePrice(coffeeName, price);

        // 손님이 지갑에서 커피 값(price)만큼의 현금을 꺼냅니다.
        long cash = customer.withDrawCash(price);
        // 손님이 캐시어에게 커피를 주문합니다.
        customer.orderCoffee(coffeeName, isTakeOut);

        // 캐시어가 손님에게 받은 현금(cash)을 매상에 더합니다.
        cashier.addAmount(cash);
        // 캐시어가 바리스타에게 주문이 들어왔음을 알립니다.
        cashier.sayOrder(coffeeName);

        // 바리스타가 주문을 확인했다고 알립니다.
        barista.noticeOrder(coffeeName);

        // 바리스타가 물과 원두를 사용하여 커피를 만듭니다. 'Coffee' 객체가 생성되어 반환됩니다.
        Coffee coffee = barista.makeUpCoffee(coffeeName, 500, 30);

        // 바리스타가 커피 제작이 완료되었음을 알립니다.
        barista.sayCoffeeReady(coffee);

        // 캐시어가 바리스타로부터 커피를 받아 포장합니다.
        Coffee coffeeCompleted = cashier.wrapUpCoffee(coffee);

        // 캐시어가 손님에게 주문한 커피가 준비되었다고 알립니다.
        cashier.sayCoffeeReady(coffeeCompleted);

        // 손님이 완성된 커피를 마십니다.
        customer.drinkCoffee(coffeeCompleted);

        // 손님이 주문한 커피가 맞는지, 그리고 포장 여부가 맞는지 확인합니다.
        if(coffeeCompleted.getCoffeeName().equals(coffeeName) && coffeeCompleted.isWrappedUp() == isTakeOut) {
            // 모든 것이 만족스러우면 손님의 기분이 좋아집니다.
            customer.upgradeMyFeeling();
        }
        // 마지막으로 손님의 현재 상태(기분, 남은 현금)를 출력합니다.
        customer.showMyInfo();
    }
}
