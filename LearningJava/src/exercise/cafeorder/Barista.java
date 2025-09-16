package exercise.cafeorder;

// 시나리오 참고
// 1. '바리스타'는 '아메리카노' 주문 확인을 알린다.
// 2. '바리스타'는 물 500mL와 원두 30g 으로 '아메리카노 커피'를 만든다.
// 3. '바리스타'는 '아메리카노 커피' 완성을 알린다

/**
 * '바리스타'의 행동을 정의하는 클래스입니다.
 * 커피 주문을 확인하고, 커피를 만들고, 완성을 알리는 역할을 합니다.
 */
public class Barista {

    // --- 속성 (필드, 멤버 변수) ---
    // 현재 바리스타 클래스는 별도의 속성(예: 이름, 경력 등)을 가지고 있지 않습니다.


    // --- 행위 (메서드) ---

    /**
     * 캐시어로부터 받은 주문을 확인했음을 알리는 메서드입니다.
     * @param coffeeName 주문받은 커피의 이름
     */
    public void noticeOrder(String coffeeName) {
        System.out.println("바리스타 : 커피주문 확인했습니다. 커피 : " + coffeeName);
    }

    /**
     * 실제로 커피를 만드는 과정을 표현하는 메서드입니다.
     * 커피 이름과 재료의 양을 받아 새로운 Coffee 객체를 생성하여 반환합니다.
     * @param coffeeName         만들 커피의 이름
     * @param waterQuantity      사용할 물의 양
     * @param coffeeBeanQuantity 사용할 원두의 양
     * @return 생성된 Coffee 객체
     */
    public Coffee makeUpCoffee(String coffeeName, long waterQuantity, long coffeeBeanQuantity){
        // Coffee 클래스의 생성자를 호출하여 새로운 커피 인스턴스를 만듭니다.
        Coffee coffee = new Coffee(coffeeName, waterQuantity, coffeeBeanQuantity);
        // 만들어진 커피 객체를 반환합니다.
        return coffee;
    }

    /**
     * 커피 제작이 완료되었음을 알리는 메서드입니다.
     * @param coffee 제작이 완료된 커피 객체
     */
    public void sayCoffeeReady(Coffee coffee) {
        // 전달받은 coffee 객체에서 커피 이름을 가져옵니다.
        String coffeeName = coffee.getCoffeeName();
        System.out.println("바리스타 : 커피 제작이 완료되었습니다. 커피 : " + coffeeName);
    }
}
