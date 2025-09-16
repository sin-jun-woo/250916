package exercise.cafeorder;

// '커피'라는 객체를 표현하기 위한 클래스입니다.
public class Coffee {

    // --- 속성 (필드, 멤버 변수) ---
    // private 접근 제어자를 사용하여 클래스 외부에서 직접 접근하는 것을 막습니다. (정보 은닉)
    private String coffeeName;          // 커피 이름 (예: "아메리카노")
    private long waterQuantity;         // 물의 양 (ml 단위)
    private long coffeeBeanQuantity;    // 원두의 양 (g 단위)
    private boolean isWrappedUp;        // 포장(테이크아웃) 여부

    // --- 행위 (메서드) ---

    /**
     * 커피를 포장 상태로 변경하는 메서드입니다.
     * isWrappedUp 필드의 값을 true로 설정합니다.
     * 접근 제어자가 명시되지 않았으므로, 동일한 패키지 내에서만 호출할 수 있습니다. (default 접근 제어)
     */
    void beWrappedUp() {
        this.isWrappedUp = true;
    }

    // --- 생성자 (Constructor) ---

    /**
     * Coffee 객체를 생성할 때 호출되는 생성자입니다.
     * 커피 이름과 재료의 양을 받아 필드를 초기화합니다.
     * @param coffeeName         생성할 커피의 이름
     * @param waterQuantity      사용한 물의 양
     * @param coffeeBeanQuantity 사용한 원두의 양
     */
    Coffee(String coffeeName, long waterQuantity, long coffeeBeanQuantity) {
        // 매개변수로 받은 값들을 현재 객체의 필드에 할당합니다.
        this.coffeeName = coffeeName;
        this.waterQuantity = waterQuantity;
        this.coffeeBeanQuantity = coffeeBeanQuantity;
        // 커피가 처음 만들어졌을 때는 포장되지 않은 상태이므로, isWrappedUp을 false로 초기화합니다.
        this.isWrappedUp = false;
    }

    // --- Getter 메서드 ---
    // private 필드의 값을 외부에서 읽을 수 있도록 제공하는 메서드들입니다.

    /**
     * 커피의 이름을 반환합니다.
     * @return 커피 이름(coffeeName)
     */
    public String getCoffeeName() {
        return coffeeName;
    }

    /**
     * 커피의 포장 여부를 반환합니다.
     * boolean 타입의 필드에 대한 Getter는 관례적으로 'is'로 시작하는 이름을 사용합니다.
     * @return 포장 여부(isWrappedUp)
     */
    public boolean isWrappedUp() {
        return isWrappedUp;
    }
}
