package exercise;

// 생년월일(BirthDay) 정보를 나타내기 위한 클래스입니다.
public class BirthDay {

    // --- 인스턴스 변수 (필드) ---
    // private 접근 제어자를 사용하여 클래스 외부에서 이 변수들에 직접 접근하는 것을 막습니다.
    // 이를 정보 은닉(Information Hiding)이라고 합니다.
    private int year;  // 태어난 연도
    private int month; // 태어난 월
    private int day;   // 태어난 일

    /**
     * year 필드의 값을 설정(변경)하는 메서드입니다. (Setter 메서드)
     * @param year 설정하고자 하는 연도 값
     */
    public void setYear(int year) {
        // 'this.year'는 이 객체의 'year' 필드를 의미하고,
        // 오른쪽의 'year'는 메서드로 전달된 매개변수를 의미합니다.
        // 'this' 키워드를 사용하여 필드와 매개변수를 구분합니다.
        this.year = year;
    }

    /**
     * 콘솔에 "Hi"라는 문자열을 출력하는 간단한 메서드입니다.
     */
    public void printHi(){
        System.out.println("Hi");
    }

    /**
     * BirthDay 객체를 생성할 때 호출되는 생성자입니다.
     * 연, 월, 일을 매개변수로 받아 각 필드를 초기화합니다.
     * 접근 제어자(public, private 등)가 명시되지 않았으므로,
     * 동일한 패키지 내에서만 이 생성자를 호출할 수 있습니다. (default 접근 제어)
     *
     * @param year  초기화할 연도
     * @param month 초기화할 월
     * @param day   초기화할 일
     */
    BirthDay(int year, int month, int day) {
        // 매개변수로 받은 값들을 현재 객체의 필드에 할당합니다.
        this.year = year;
        this.month = month;
        this.day = day;

        // 객체가 생성되는 과정에서 printHi() 메서드를 호출합니다.
        // 'this.printHi()'는 'printHi()'와 동일하게 동작하며,
        // 현재 객체의 메서드를 호출한다는 의미를 명확히 합니다.
        this.printHi();
    }
}
