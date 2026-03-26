package week1.day5;

public class Project {
    static double avgScore(int[] score) {
        int sum = 0;
        for (int s : score) {
            sum = sum + s;
        }
        return (double) sum / score.length;
    }

    public static void main(String[] args) {
        String[] name = {"곽민경", "박지현", "최윤녕", "박현지", "홍지연"};
        int[] score = {100, 80, 79, 69, 55};

        for (int i = 0; i < name.length; i++) {
            System.out.println(name[i] + ": " + score[i]);
        }
        double avg = avgScore(score);
        System.out.println("평균: " + avg + "점");

        String result = (avg >= 60) ? "결과: 합격" : "결과: 불합격";
        System.out.println(result);
    }
}
