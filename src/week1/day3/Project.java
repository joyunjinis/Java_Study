package week1.day3;

import java.util.Scanner;

public class Project {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("궁금한 달은 언제인가요?: ");
        int month = sc.nextInt();

        String season = "";

        switch (month) {
            case 3: case 4: case 5:
                season = "봄";
                break;
            case 6: case 7: case 8:
               season = "여름";
                break;
            case 9: case 10: case 11:
                season = "가을";
                break;
            case 12: case 1: case 2:
                season = "겨울";
                break;
            default:
               break;
        }
        String result = season.isEmpty() ? "잘못된 입력" : "현재 계절은 " + season + " 입니다";
        System.out.println(result);
    }
}
