package week1.day2;

public class Main {
    public static void main(String[] args) {
        // 변수
        int age = 24;
        double height = 159.3;
        String hobby = "카페가기";
        boolean female = true;

        System.out.println(age);
        System.out.println(height);
        System.out.println(hobby);
        System.out.println(female);

        System.out.println();

        // 연산자
        int a = 10;
        int b = 11;

        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);

        System.out.println();

        // 비교 연산자
        System.out.println(a > b);
        System.out.println(a < b);
        System.out.println(a >= b);
        System.out.println(a <= b);
        System.out.println(a == b);
        System.out.println(a != b);

        System.out.println();

        // 형변환
        int i = 10;
        double j = i;
        System.out.println(j);

        double k = 399.9;
        int h = (int) k;
        System.out.println(h);
    };
};