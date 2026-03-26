package week1.day5;

public class Method {

    // 메서드 정의
    static void sayHello() {
        System.out.println("안녕하세요");
    }

    // 값을 받는 메서드 (매개변수)
    static void greet(String name) {
        System.out.println("안녕하세요 " + name + "님");
    }

    // 값을 돌려주는 메서드 (return)
    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        sayHello();
        greet("조윤진");
        int result = add(3, 5);
        System.out.println(result);
    }
}

// void -> 반환값 없음
// int -> 값을 돌려줌


