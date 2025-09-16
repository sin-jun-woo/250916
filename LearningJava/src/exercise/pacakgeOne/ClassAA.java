package exercise.pacakgeOne;

/**
 * 이 클래스는 ClassA와 동일한 패키지(pacakgeOne)에 위치합니다.
 * ClassA의 멤버(필드, 메서드)에 접근하여 접근 제어자의 동작을 확인하는 역할을 합니다.
 */
public class ClassAA {

    /**
     * ClassA의 public 멤버에 접근을 테스트하는 메서드입니다.
     * public 멤버는 어떤 클래스에서든 접근이 가능합니다.
     */
    void testPublic(ClassA classA){
        // ClassA의 publicStr 필드는 public이므로 동일 패키지 내에서 당연히 접근 가능합니다.
        String str = classA.publicStr;
        // ClassA의 methodPublic() 메서드도 public이므로 호출 가능합니다.
        classA.methodPublic();
    };

    /**
     * ClassA의 private 멤버에 접근을 테스트하는 메서드입니다.
     * private 멤버는 오직 해당 멤버가 선언된 클래스(ClassA) 내부에서만 접근할 수 있습니다.
     */
    void testPrivate(ClassA classA) {
        // 아래 코드들은 주석을 해제하면 컴파일 에러가 발생합니다.
        // private 멤버는 같은 패키지에 있는 다른 클래스(ClassAA)에서도 접근할 수 없습니다.
//        String str = classA.privateStr;   // 에러: privateStr 필드는 ClassA에서 private 접근 권한을 가집니다.
//        classA.methodPrivate();  // 에러: methodPrivate() 메서드는 ClassA에서 private 접근 권한을 가집니다.
    }

    /**
     * ClassA의 default (package-private) 멤버에 접근을 테스트하는 메서드입니다.
     * default 멤버는 동일한 패키지 내에서만 접근할 수 있습니다.
     */
    void testDefault(ClassA classA) {
        // ClassA와 ClassAA는 'pacakgeOne'이라는 동일한 패키지에 속해 있으므로,
        // 접근 제어자가 명시되지 않은 default 멤버에 접근할 수 있습니다.
        String str = classA.defaultStr; // 접근 가능
        classA.methodDefault(); // 접근 가능
    }
}
