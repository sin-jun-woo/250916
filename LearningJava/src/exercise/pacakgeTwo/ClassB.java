package exercise.pacakgeTwo;

// 다른 패키지에 있는 ClassA를 사용하기 위해 import 합니다.
import exercise.pacakgeOne.ClassA;

/**
 * 이 클래스는 다른 패키지(pacakgeOne)에 있는 ClassA의 멤버(필드, 메서드)에
 * 접근을 시도하여 접근 제어자의 동작을 확인하는 역할을 합니다.
 */
public class ClassB {

    /**
     * ClassA의 public 멤버에 접근을 테스트하는 메서드입니다.
     * public 멤버는 어떤 패키지에서든 접근이 가능합니다.
     */
    public void testPublish(ClassA classA){
        // ClassA의 publicStr 필드는 public으로 선언되었으므로 다른 패키지에서도 접근할 수 있습니다.
        String str = classA.publicStr;

        // ClassA의 methodPublic() 메서드도 public으로 선언되었으므로 호출할 수 있습니다.
        classA.methodPublic();
    }

    /**
     * ClassA의 private 멤버에 접근을 테스트하는 메서드입니다.
     * private 멤버는 오직 해당 멤버가 선언된 클래스(ClassA) 내부에서만 접근할 수 있습니다.
     */
    public void testPrivate(ClassA classA) {
        // 아래 코드들은 주석을 해제하면 컴파일 에러가 발생합니다.
        // private으로 선언된 멤버는 외부 클래스, 특히 다른 패키지의 클래스에서는 절대 접근할 수 없습니다.

//        String str = classA.privateStr; // 에러: privateStr 필드는 ClassA에서 private 접근 권한을 가집니다.
//        classA.methodPrivate(); // 에러: methodPrivate() 메서드는 ClassA에서 private 접근 권한을 가집니다.
    }

    /**
     * ClassA의 default (package-private) 멤버에 접근을 테스트하는 메서드입니다.
     * default 멤버는 동일한 패키지 내에서만 접근할 수 있습니다.
     */
    public void testDefault(ClassA classA) {
        // 아래 코드들은 주석을 해제하면 컴파일 에러가 발생합니다.
        // ClassA는 'pacakgeOne'에 있고, 이 클래스(ClassB)는 'pacakgeTwo'에 있으므로
        // default 멤버에 접근할 수 없습니다.

//        String str = classA.defaultStr; // 에러: defaultStr 필드는 public이 아니므로 다른 패키지에서 접근할 수 없습니다.
//        classA.methodDefault(); // 에러: methodDefault() 메서드는 public이 아니므로 다른 패키지에서 접근할 수 없습니다.
    }
}
