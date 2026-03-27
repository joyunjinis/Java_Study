package week2.day1;

// 클래스
public class Car {
    String brand; // 필드 속성
    int speed;

    // 생성자
    Car(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    void accelerate() {
        speed += 10;
        System.out.println(brand + "속도: " + speed);
    }

}
