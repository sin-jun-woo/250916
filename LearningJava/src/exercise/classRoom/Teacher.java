package exercise.classRoom;

// '선생님'에 대한 정보를 나타내기 위한 클래스입니다.
public class Teacher {

    // --- 속성 (필드, 멤버 변수) ---
    // private 접근 제어자를 사용하여 클래스 외부에서의 직접적인 접근을 막고,
    // 정보 은닉을 구현합니다.

    // 학교 정보
    private String schoolName; // 선생님이 소속된 학교 이름 (현재 코드에서는 사용되지 않음)

    // 담당 과목
    // Teacher 클래스는 Subject 클래스의 객체를 멤버 변수로 가집니다.
    // 이를 'has-a' 관계(포함 관계)라고 합니다. 즉, "선생님은 과목을 가진다"
    private Subject subject;

    // 기본 정보
    private String name;   // 선생님의 이름
    private String gender; // 선생님의 성별

    //--- 행위 (메서드) ---

    /**
     * 학생을 가르치는 행위를 표현하는 메서드입니다.
     * @param student     가르칠 대상 학생 객체
     * @param subjectName 가르치는 과목의 이름 (문자열)
     */
    void teach(Student student, String subjectName) {
        // 매개변수로 받은 student 객체의 getName() 메서드를 호출하여 학생의 이름을 가져옵니다.
        String studentName = student.getName();
        // 형식에 맞춰 콘솔에 가르치는 상황을 출력합니다.
        System.out.printf("선생 : %s 학생에게 %s 과목을 가르치고 있습니다.\n", studentName, subjectName);
    }


    // --- 생성자 (Constructor) ---

    /**
     * 기본 생성자입니다.
     * 매개변수 없이 객체를 생성할 때 사용됩니다.
     */
    Teacher() {
        // 특별한 초기화 로직이 없습니다.
    }

    /**
     * 선생님의 정보와 담당 과목 정보를 받아 객체를 생성하는 생성자입니다.
     * @param name        선생님의 이름
     * @param gender      선생님의 성별
     * @param subjectName 담당 과목의 이름
     * @param subjectCode 담당 과목의 코드
     */
    Teacher(String name, String gender, String subjectName, String subjectCode) {
        // 매개변수로 받은 name과 gender를 현재 객체의 필드에 할당합니다.
        this.name = name;
        this.gender = gender;

        // 생성자 내부에서 새로운 Subject 객체를 생성합니다.
        Subject subject = new Subject();
        // 생성된 Subject 객체의 이름과 코드를 설정합니다.
        subject.setSubjectName(subjectName);
        subject.setSubjectCode(subjectCode);

        // 완성된 Subject 객체를 현재 Teacher 객체의 subject 필드에 할당합니다.
        this.subject = subject;
    }

    // --- Getter 메서드 ---

    /**
     * private으로 선언된 name 필드의 값을 외부에서 읽을 수 있도록 제공하는 메서드입니다.
     * @return 선생님의 이름(name)
     */
    public String getName(){
        return name;
    }

}
