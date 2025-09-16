package exercise.classRoom;

// '시험'에 대한 정보를 담기 위한 클래스입니다.
public class Test {

    // --- 속성 (필드, 멤버 변수) ---
    // 이 클래스의 객체(인스턴스)가 가질 데이터들입니다.
    // 접근 제어자가 명시되지 않았으므로, 동일한 패키지 내에서만 접근 가능한 'default' 접근 수준을 가집니다.

    String testName;    // 시험의 이름 (예: "중간고사")
    String place;       // 시험을 보는 장소 (예: "3학년 2반 교실")
    String startDate;   // 시험 시작 날짜 (예: "2023-10-26")
    String endDate;     // 시험 종료 날짜 (예: "2023-10-27")

    // 시험에 포함되는 과목들을 나타냅니다.
    // Subject 클래스 타입의 객체를 참조할 수 있는 변수들입니다.
    // 이는 Test 클래스가 Subject 클래스와 관계를 맺고 있음을 의미합니다. (has-a 관계)
    Subject testSubject1;   // 첫 번째 시험 과목
    Subject testSubject2;   // 두 번째 시험 과목
    Subject testSubject3;   // 세 번째 시험 과목

    // --- 행위 (메서드) ---
    // 이 주석 아래에는 이 클래스의 객체가 수행할 수 있는 동작(메서드)들이 위치하게 됩니다.
    // (현재는 정의된 메서드가 없습니다.)
}
