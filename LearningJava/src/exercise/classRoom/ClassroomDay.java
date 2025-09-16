package exercise.classRoom;

// 이 클래스는 프로그램의 실행 시작점(main 메서드)을 포함합니다.
public class ClassroomDay {

    /**
     * Java 애플리케이션이 실행될 때 가장 먼저 호출되는 main 메서드입니다.
     * @param args 프로그램 실행 시 전달되는 인자들 (이 코드에서는 사용되지 않음)
     */
    public static void main(String[] args) {

        // --- 인스턴스(객체) 생성 ---
        // Student 클래스의 생성자를 호출하여 4명의 학생 객체를 생성합니다.
        // 각 학생은 학교, 학년, 반, 번호, 이름, 성별 정보를 가지고 초기화됩니다.
        Student student1 = new Student("school", 1, 3, 20, "Bob", "Male");
        Student student2 = new Student("school", 2, 3, 25, "Alice", "Female");
        Student student3 = new Student("school", 2, 3, 30, "Taylor", "Female");
        Student student4 = new Student("school", 2, 3, 35, "Lula", "Female");

        // Teacher 클래스의 생성자를 호출하여 1명의 선생님 객체를 생성합니다.
        // 선생님은 이름, 성별, 담당 과목명, 과목 코드를 가지고 초기화됩니다.
        Teacher teacher = new Teacher("Tom", "Female", "국어", "AB001");

        // 가르치고 배울 과목의 이름을 저장하는 문자열 변수를 선언합니다.
        String subjectName = "국어";

        // --- 본격적인 로직 흐름 시작 ---
        // 선생님(teacher)이 학생1(student1)에게 국어(subjectName)를 가르치는 상황을 시뮬레이션합니다.
        teacher.teach(student1, subjectName);
        // 학생1(student1)이 선생님(teacher)에게 국어(subjectName)를 배우는 상황을 시뮬레이션합니다.
        student1.study(teacher, subjectName);

        // 위와 동일한 과정을 학생2, 3, 4에 대해 반복합니다.
        teacher.teach(student2, subjectName);
        student2.study(teacher, subjectName);

        teacher.teach(student3, subjectName);
        student3.study(teacher, subjectName);

        teacher.teach(student4, subjectName);
        student4.study(teacher, subjectName);
    }
}
