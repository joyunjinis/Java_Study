package week2.day2;

public class Main {
    public static void main(String[] args) {
        // 캡슐화
        Person p = new Person();
        p.setName("조윤진");
        p.setAge(24);

        System.out.println(p.getName());
        System.out.println(p.getAge());

        System.out.println();

        // 상속
        Dog dog = new Dog("가을");
        dog.eat(); // 부모에게 물려받은 메소드
        dog.bark(); // 자식 고유의 메서드

        // 메서드 오버라이딩
        // 부모 클래스에서 물려받은 메서드를 자식 클래스에서 재정의 하는것
        dog.sound();
    }
}
