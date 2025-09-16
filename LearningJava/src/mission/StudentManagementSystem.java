package mission;

// 학생 관리 시스템의 기능을 정의하는 클래스입니다.
public class StudentManagementSystem {

    // --- 속성 (필드, 멤버 변수) ---
    // private 접근 제어자를 사용하여 외부에서 직접 접근하는 것을 막습니다.
    private Student[] studentsArray; // Student 객체들을 저장할 배열
    private int size;                // 현재 배열에 저장된 학생의 수

    // --- 생성자 (Constructor) ---
    /**
     * StudentManagementSystem 객체를 생성할 때 호출됩니다.
     * @param array 시스템이 관리할 수 있는 최대 학생 수를 의미합니다.
     */
    public StudentManagementSystem(int array) {
        // 매개변수로 받은 크기만큼의 Student 배열을 생성하여 studentsArray 필드에 할당합니다.
        this.studentsArray = new Student[array];
        // 시스템이 처음 생성될 때는 저장된 학생이 없으므로 size를 0으로 초기화합니다.
        this.size = 0;
    }

    // --- 행동 (메서드) ---

    /**
     * 시스템에 새로운 학생 정보를 추가하는 메서드입니다.
     * @param student 추가할 학생 객체
     */
    public void addStudent(Student student) {
        // 현재 저장된 학생 수(size)가 배열의 최대 크기(studentsArray.length)보다 작은지 확인합니다.
        if(size < studentsArray.length) {
            // 배열의 비어있는 다음 위치(size 인덱스)에 학생 객체를 저장합니다.
            studentsArray[size] = student;
            // 학생을 추가했으므로, 저장된 학생 수를 1 증가시킵니다.
            size++;
            System.out.println("학생 추가 : " + student.getName());
        } else {
            // 배열이 가득 찼을 경우, 더 이상 추가할 수 없음을 알립니다.
            System.out.println("학생 데이터베이스가 다 찼습니다.");
        }
    }

    /**
     * 학번(number)을 기준으로 학생을 검색하고 정보를 출력하는 메서드입니다.
     * @param number 검색할 학생의 학번
     */
    public void searchStudent(int number) {
        // 배열에 저장된 학생 수(size)만큼 반복문을 실행합니다.
        for(int i = 0; i < size; i++) {
            // 배열의 i번째 학생 객체의 학번이 매개변수로 받은 학번과 일치하는지 확인합니다.
            if(studentsArray[i].getNumber() == number) {
                // 학생을 찾았을 경우, 메시지와 함께 학생 정보를 출력합니다.
                System.out.println("학생을 찾았습니다.");
                System.out.println("이름: " + studentsArray[i].getName());
                System.out.println("학번: " + studentsArray[i].getNumber());
                System.out.println("전공: " + studentsArray[i].getMajor());
                System.out.println("학년: " + studentsArray[i].getGrade());
                // 학생을 찾았으므로 메서드를 즉시 종료합니다.
                return;
            }
        }
        // 반복문이 끝날 때까지 학생을 찾지 못했을 경우, 해당 메시지를 출력합니다.
        System.out.println("학생을 찾을 수 없습니다.");
    }

    /**
     * 시스템에서 특정 학생 정보를 삭제하는 메서드입니다.
     * @param student 삭제할 학생 객체
     */
    public void removeStudent(Student student) {
        // 배열에 저장된 학생 수(size)만큼 반복문을 실행합니다.
        for(int i = 0; i < size; i++) {
            // 배열의 i번째 요소가 삭제할 학생 객체와 동일한지 참조(주소값)를 비교합니다.
            if (studentsArray[i] == student) {
                // 학생을 찾았으면, 삭제할 위치(i)부터 배열의 끝까지 한 칸씩 앞으로 당깁니다.
                for (int j = i; j < size - 1; j++) {
                    studentsArray[j] = studentsArray[j + 1];
                }
                // 배열의 마지막 유효 요소를 null로 만들어 가비지 컬렉션의 대상이 되게 합니다.
                studentsArray[size - 1] = null;
                // 학생을 삭제했으므로, 저장된 학생 수를 1 감소시킵니다.
                size--;
                System.out.println("학생 삭제 : " + student.getName());
                // 학생을 삭제했으므로 메서드를 즉시 종료합니다.
                return;
            }
        }
        // 반복문이 끝날 때까지 학생을 찾지 못했을 경우, 해당 메시지를 출력합니다.
        System.out.println("학생을 찾을 수 없습니다.");
    }
}
