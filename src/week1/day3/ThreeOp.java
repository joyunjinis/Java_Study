package week1.day3;

import java.util.Scanner;

public class ThreeOp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("점수를 입력하세요: ");
        int score = sc.nextInt();

        String result = (score >= 60) ? "합격" : "불합격";
        System.out.println(result);
    }
}
