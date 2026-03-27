package week2.day3;

public abstract class Shape {
    String color;

    // 일반 메서드 -> 구현 있음
    void printColor() {
        System.out.println("색상: " + color);
    }

    // 추상 메서드 -> 구현 없음, 자식이 반드시 구현해야 함
    abstract void draw();
}
