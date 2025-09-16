package exercise;

public class ThisTest {
    // Java 애플리케이션의 시작점인 main 메서드입니다.
    public static void main(String[] args) {

        // 1. Person 클래스의 인스턴스(객체) 생성
        // 이름만 인자로 받는 생성자 `Person(String name)`를 호출합니다.
        // 이 생성자는 내부적으로 `this(name, "unknown")`을 호출하고,
        // 그 생성자는 다시 `this(name, "unknown", -1)`을 호출하여 인스턴스를 초기화합니다. (생성자 체이닝)
        Person person1 = new Person("강철중");

        // 이름과 성별을 인자로 받는 생성자 `Person(String name, String gender)`를 호출합니다.
        // 이 생성자는 내부적으로 `this(name, gender, -1)`을 호출하여 인스턴스를 초기화합니다.
        Person person2 = new Person("이민호", "Male");

        // 이름, 성별, 나이를 모두 인자로 받는 생성자 `Person(String name, String gender, int age)`를 호출합니다.
        Person person3 = new Person("아이유", "Female", 30);

        // 2. 각 인스턴스의 정보를 출력
        // showMyself() 메서드를 호출하여 각 Person 객체의 필드(name, gender, age) 값을 출력합니다.
        person1.showMyself(); // 출력: Person 인스턴스 : name: 강철중, gender: unknown, age: -1
        person2.showMyself(); // 출력: Person 인스턴스 : name: 이민호, gender: Male, age: -1
        person3.showMyself(); // 출력: Person 인스턴스 : name: 아이유, gender: Female, age: 30

        // 3. 'this'를 사용하여 자기 자신을 반환하는 메서드 테스트
        // person1.returnMyself()는 person1 객체 자기 자신의 참조(메모리 주소)를 반환합니다.
        // 따라서 person11은 person1과 동일한 인스턴스를 가리키게 됩니다.
        Person person11 = person1.returnMyself();
        Person person22 = person2.returnMyself();
        Person person33 = person3.returnMyself();

        // 4. 반환된 참조 값 출력
        // System.out.println()으로 객체를 출력하면, 기본적으로 "클래스이름@해시코드" 형태로 출력됩니다.
        // 아래 출력 결과를 보면 person1과 person11의 주소값이 같다는 것을 간접적으로 확인할 수 있습니다.
        // (정확히는 person1을 출력했을 때와 person11을 출력했을 때 같은 결과가 나옵니다)
        System.out.println(person11); // 예: exercise.Person@1b6d3586
        System.out.println(person22); // 예: exercise.Person@4554617c
        System.out.println(person33); // 예: exercise.Person@74a14482
    }
}
