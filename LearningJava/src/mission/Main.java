package mission;

// 이 클래스는 프로그램의 실행 시작점(main 메서드)을 포함합니다.
public class Main {
    /**
     * Java 애플리케이션이 실행될 때 가장 먼저 호출되는 main 메서드입니다.
     * 학생 관리 시스템의 기능을 순서대로 시뮬레이션합니다.
     * @param args 프로그램 실행 시 전달되는 인자들 (이 코드에서는 사용되지 않음)
     */
    public static void main(String[] args) {
        // StudentManagementSystem 클래스의 생성자를 호출하여 시스템 객체를 생성합니다.
        // 생성자의 인자로 2를 전달하여, 최대 2명의 학생 정보를 저장할 수 있는 배열을 내부적으로 생성합니다.
        StudentManagementSystem system = new StudentManagementSystem(2);

        // 첫 번째 학생 객체를 생성합니다. 이름, 학번, 전공, 학년 정보를 전달합니다.
        Student student1 = new Student("홍길동", 12345, "컴퓨터공학", 3);
        // 생성된 학생 객체를 시스템에 추가합니다.
        system.addStudent(student1);

        // 두 번째 학생 객체를 생성합니다.
        Student student2 = new Student("이순신", 67890, "수학", 2);
        // 생성된 학생 객체를 시스템에 추가합니다.
        system.addStudent(student2);

        // 콘솔에 안내 메시지를 출력합니다.
        System.out.println("학생 검색 시작하겠습니다.");
        // 학번(12345)을 기준으로 학생을 검색하고, 찾은 경우 정보를 출력합니다.
        system.searchStudent(12345);

        // 콘솔에 안내 메시지를 출력합니다.
        System.out.println("학생 검색 삭제하겠습니다.");
        // 첫 번째 학생(student1) 객체를 시스템에서 삭제합니다.
        system.removeStudent(student1);

        // 콘솔에 안내 메시지를 출력합니다.
        System.out.println("학생 검색 시작하겠습니다.");
        // 이전에 삭제된 학생의 학번(12345)으로 다시 검색을 시도합니다.
        // "학생을 찾을 수 없습니다." 메시지가 출력될 것으로 예상됩니다.
        system.searchStudent(12345);
    }
}
