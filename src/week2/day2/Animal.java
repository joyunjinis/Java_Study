package week2.day2;

// 부모 클래스
public class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    void eat () {
        System.out.println(name + "이 밥을 먹는다.");
    }
    void sound () {
        System.out.println("동물이 소리를 낸다");
    }
}
