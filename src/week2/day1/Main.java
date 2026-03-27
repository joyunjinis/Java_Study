package week2.day1;

public class Main {
    public static void main(String[] args) {
        // 객체
        Car car1 = new Car("현대", 0);
        car1.accelerate(); // 현재 속도: 10

        Car car2 = new Car("기아", 0);
        car2.accelerate();

        System.out.println();

        // 메서드 오버로딩
        Calculator calc = new Calculator();

        System.out.println(calc.add(1,2));
        System.out.println(calc.add(2,3,5));
        System.out.println(calc.add(1.2, 2.3));
    }
}
