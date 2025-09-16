package exercise.classRoom;

// '과목'에 대한 정보를 나타내기 위한 클래스입니다.
public class Subject {

    // --- 속성 (필드, 멤버 변수) ---
    // private 접근 제어자를 사용하여 클래스 외부에서 직접 접근하는 것을 막습니다. (정보 은닉)
    // 필드의 값은 오직 이 클래스 내부에 정의된 메서드(Setter)를 통해서만 설정할 수 있습니다.
    private String subjectName; // 과목의 이름 (예: "국어", "수학")
    private String subjectCode; // 과목의 고유 코드 (예: "AB001")

    /**
     * 과목의 이름을 설정(변경)하는 메서드입니다. (Setter 메서드)
     * 접근 제어자가 명시되지 않았으므로, 동일한 패키지('exercise.classRoom') 내에서만 호출할 수 있습니다. (default 접근 제어)
     * @param subjectName 설정하고자 하는 과목 이름
     */
    void setSubjectName(String subjectName) {
        // 'this.subjectName'은 이 객체의 'subjectName' 필드를 의미하고,
        // 오른쪽의 'subjectName'은 메서드로 전달된 매개변수를 의미합니다.
        // 'this' 키워드를 사용하여 필드와 매개변수를 명확히 구분합니다.
        this.subjectName = subjectName;
    }

    /**
     * 과목의 코드를 설정(변경)하는 메서드입니다. (Setter 메서드)
     * 접근 제어자가 명시되지 않았으므로, 동일한 패키지 내에서만 호출할 수 있습니다. (default 접근 제어)
     * @param subjectCode 설정하고자 하는 과목 코드
     */
    void setSubjectCode(String subjectCode) {
        // 'this.subjectCode'는 이 객체의 'subjectCode' 필드를 의미하고,
        // 오른쪽의 'subjectCode'는 메서드로 전달된 매개변수를 의미합니다.
        this.subjectCode = subjectCode;
    }
}
