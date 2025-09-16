package exercise.classRoom;

// '학생'에 대한 정보를 나타내기 위한 클래스입니다.
public class Student {

    // --- 속성 (필드, 멤버 변수) ---
    // private 접근 제어자를 사용하여 클래스 외부에서 직접 접근하는 것을 막습니다. (정보 은닉)
    private String schoolName;      // 학교 이름
    private int classYear;          // 학년
    private int classroomNumbers;   // 반
    private int studentNumber;      // 번호

    // 학생의 기본 정보
    private String name;    // 이름
    private String gender;  // 성별

    // --- 행위 (메서드) ---

    /**
     * 학생이 공부하는 행위를 표현하는 메서드입니다.
     * @param teacher     가르쳐주는 선생님 객체
     * @param subjectName 배우는 과목의 이름
     */
    void study(Teacher teacher, String subjectName) {
        // 매개변수로 받은 teacher 객체의 getName() 메서드를 호출하여 선생님의 이름을 가져옵니다.
        String teacherName = teacher.getName();
        // 형식에 맞춰 콘솔에 공부하는 상황을 출력합니다.
        System.out.printf("학생 : 저는 %s 선생님에게 %s 과목을 배웁니다\n", teacherName, subjectName);
    }

    // --- 생성자 (Constructor) ---
    // 생성자는 'new Student(...)'와 같이 객체를 생성할 때 호출되어 필드를 초기화하는 역할을 합니다.

    /**
     * 기본 생성자입니다.
     * 매개변수 없이 객체를 생성할 때 사용됩니다.
     */
    Student() {
        // 특별한 초기화 로직이 없습니다.
    }

    /**
     * 이름과 성별만으로 학생 객체를 생성하는 생성자입니다.
     * @param name   학생의 이름
     * @param gender 학생의 성별
     */
    Student(String name, String gender) {
//        this.name = name;
//        this.gender = gender;
        // 'this(...)'를 사용하여 이 클래스의 다른 생성자를 호출합니다. (생성자 체이닝)
        // 학교, 학년, 반, 번호에 기본값을 넣고, 모든 필드를 초기화하는 아래의 메인 생성자를 호출합니다.
        this("School", 1, 3, -1, name, gender);
    }

    /**
     * 모든 정보를 받아 학생 객체를 생성하는 메인 생성자입니다.
     * @param schoolName       학교 이름
     * @param classYear        학년
     * @param classroomNumbers 반
     * @param studentNumber    번호
     * @param name             이름
     * @param gender           성별
     */
    Student(String schoolName, int classYear, int classroomNumbers, int studentNumber, String name, String gender) {
        // 'this.필드명 = 매개변수명' 형식으로 객체의 각 필드를 초기화합니다.
        this.schoolName = schoolName;
        this.classYear = classYear;
        this.classroomNumbers = classroomNumbers;
        this.studentNumber = studentNumber;
        this.name = name;
        this.gender = gender;
    }

    // --- Getter 메서드 ---

    /**
     * private으로 선언된 name 필드의 값을 외부에서 읽을 수 있도록 제공하는 메서드입니다.
     * @return 학생의 이름(name)
     */
    public String getName() {
        // 현재 객체의 name 필드 값을 반환합니다. 'this.'는 생략 가능합니다.
        return this.name;
    }
}
