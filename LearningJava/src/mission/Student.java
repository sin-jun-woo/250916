package mission;

// '학생'의 정보를 담기 위한 클래스(설계도)입니다.
public class Student {

    // --- 속성 (필드, 멤버 변수) ---
    // private 접근 제어자를 사용하여 클래스 외부에서 직접 필드에 접근하는 것을 막습니다.
    // 이를 정보 은닉(Encapsulation)이라고 하며, 데이터의 무결성을 보호합니다.
    private String name;    // 학생의 이름
    private long number;    // 학생의 학번
    private String major;   // 학생의 전공
    private int grade;      // 학생의 학년

    // --- 행동 (메서드) ---
    // (현재는 Getter/Setter 외에 다른 특정 행동 메서드는 정의되어 있지 않습니다.)


    // --- 생성자 (Constructor) ---
    // 생성자는 'new Student(...)'와 같이 객체를 생성(인스턴스화)할 때 호출되어 필드를 초기화하는 역할을 합니다.

    /**
     * 기본 생성자입니다.
     * 매개변수 없이 객체를 생성할 때 사용됩니다.
     * 필드는 각 타입의 기본값(String은 null, int/long은 0)으로 초기화됩니다.
     */
    Student(){

    }

    /**
     * 모든 필드 값을 매개변수로 받아 학생 객체를 생성하는 생성자입니다.
     * @param name   학생의 이름
     * @param number 학생의 학번
     * @param major  학생의 전공
     * @param grade  학생의 학년
     */
    public Student(String name, long number, String major, int grade) {
        // 'this.name'은 이 객체의 'name' 필드를, 오른쪽의 'name'은 매개변수를 의미합니다.
        // 'this' 키워드를 사용하여 필드와 매개변수를 구분합니다.
        this.name = name;
        this.number = number;
        this.major = major;
        this.grade = grade;
    }


    // --- Getter와 Setter 메서드 ---
    // private 필드에 안전하게 접근(읽거나 수정)할 수 있는 통로 역할을 하는 public 메서드들입니다.

    /**
     * 학생의 이름(name)을 반환하는 Getter 메서드입니다.
     * @return 학생의 이름
     */
    public String getName() {
        return name;
    }

    /**
     * 학생의 학번(number)을 반환하는 Getter 메서드입니다.
     * @return 학생의 학번
     */
    public long getNumber() {
        return number;
    }

    /**
     * 학생의 학년(grade)을 반환하는 Getter 메서드입니다.
     * @return 학생의 학년
     */
    public int getGrade() {
        return grade;
    }

    /**
     * 학생의 전공(major)을 반환하는 Getter 메서드입니다.
     * @return 학생의 전공
     */
    public String getMajor() {
        return major;
    }

    /**
     * 학생의 전공(major)을 설정(변경)하는 Setter 메서드입니다.
     * @param major 새로 설정할 전공명
     */
    public void setMajor(String major) {
        this.major = major;
    }

    /**
     * 학생의 학년(grade)을 설정(변경)하는 Setter 메서드입니다.
     * @param grade 새로 설정할 학년
     */
    public void setGrade(int grade) {
        this.grade = grade;
    }
}
