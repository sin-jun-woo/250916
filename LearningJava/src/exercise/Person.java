package exercise;

// 사람(Person)의 정보를 표현하기 위한 클래스입니다.
public class Person {

    // --- 인스턴스 변수 (필드) ---
    // private 접근 제어자를 사용하여 외부에서 직접 접근하는 것을 막고,
    // 클래스 내부의 메서드를 통해서만 값을 다룰 수 있도록 합니다. (정보 은닉)
    private String name;   // 이름
    private String gender; // 성별
    private int age;      // 나이

    /**
     * 현재 객체(인스턴스)가 가진 필드 값(이름, 성별, 나이)을 콘솔에 출력하는 메서드입니다.
     * 'this.name'은 이 객체 자신의 'name' 필드를 가리킵니다.
     */
    public void showMyself(){
        System.out.printf("Person 인스턴스 : name: %s, gender: %s, age: %d\n", this.name, this.gender, this.age);
    }

    // --- 생성자 (Constructors) ---
    // 생성자는 'new Person(...)'과 같이 객체를 생성할 때 호출되어 필드를 초기화하는 역할을 합니다.

    /**
     * 이름(name)만 인자로 받는 생성자입니다.
     * 'this(name, "unknown")' 코드를 통해, 이 클래스 안에 있는 다른 생성자
     * Person(String name, String gender)를 호출합니다.
     * 이렇게 하면 성별(gender)과 나이(age)의 기본값을 설정하는 로직을 재사용할 수 있습니다.
     */
    public Person(String name){
        this(name, "unknown"); // 아래에 있는 Person(String, String) 생성자를 호출
    }

    /**
     * 이름(name)과 성별(gender)을 인자로 받는 생성자입니다.
     * 'this(name, gender, -1)' 코드를 통해, 모든 값을 인자로 받는 메인 생성자를 호출하여
     * 나이(age)의 기본값을 -1로 설정합니다.
     */
    public Person(String name, String gender){
        this(name, gender, -1); // 아래에 있는 Person(String, String, int) 생성자를 호출
    }

    /**
     * 이름, 성별, 나이를 모두 인자로 받아 필드를 초기화하는 메인 생성자입니다.
     * 'this.name = name;' 에서 'this.name'은 이 객체의 필드를 의미하고,
     * 오른쪽의 'name'은 생성자로 전달된 매개변수를 의미합니다.
     * 이처럼 'this'는 필드와 매개변수의 이름이 같을 때 명확하게 구분해주는 역할을 합니다.
     */
    public Person(String name, String gender, int age) {
        this.name = name;
        this.gender = gender;
        this.age = age;
    }

    /**
     * 현재 객체(인스턴스) 자기 자신을 반환하는 메서드입니다.
     * 'this'는 현재 객체의 참조(메모리 주소)를 가리키는 키워드입니다.
     * 이 메서드를 호출하면, 메서드를 호출한 객체 자신이 그대로 반환됩니다.
     * @return 현재 Person 객체(this)
     */
    public Person returnMyself(){
        return this;
    }


}
