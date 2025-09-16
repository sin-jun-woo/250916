package exercise.pacakgeOne;

/**
 * 이 클래스는 다양한 접근 제어자를 가진 멤버(필드와 메서드)들을 정의하여,
 * 다른 클래스에서 이 멤버들에 대한 접근 가능 여부를 테스트하기 위한 기준 클래스입니다.
 */
public class ClassA {

    // --- public 멤버 ---
    // 'public'으로 선언된 멤버는 어떤 패키지의 어떤 클래스에서든 접근할 수 있습니다.
    public String publicStr;      // public 필드
    public void methodPublic() {}; // public 메서드

    // --- private 멤버 ---
    // 'private'으로 선언된 멤버는 오직 이 클래스(ClassA) 내부에서만 접근할 수 있습니다.
    private String privateStr;     // private 필드
    private void methodPrivate() {}; // private 메서드

    // --- default (package-private) 멤버 ---
    // 접근 제어자를 명시하지 않으면 'default'가 되며, 같은 패키지 내에서만 접근할 수 있습니다.
    String defaultStr;           // default 필드
    void methodDefault() {};     // default 메서드

    /**
     * 클래스 내부에서 private 멤버에 접근하는 것을 테스트하는 메서드입니다.
     */
    void testPrivate() {
        // private 멤버는 선언된 클래스 내부에서는 자유롭게 접근할 수 있습니다.
        String str = privateStr;    // 접근 가능
        methodPrivate();            // 접근 가능
    }

}
