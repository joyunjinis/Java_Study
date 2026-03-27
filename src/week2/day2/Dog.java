package week2.day2;

// 자식 클래스
public class Dog extends Animal {

    // super 메서드
    // 부모 클래스의 생성자나 메서드 호출 시 사용
    Dog(String name) {
        super(name);
    }

    void bark() {
        System.out.println(name + "이 짖는다.");
    }

    // 부모 메서드 재정의 메서드
    @Override
    void sound() {
        System.out.println(name + "이 멍멍!");
    }
}
