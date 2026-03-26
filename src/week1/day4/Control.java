package week1.day4;

public class Control {
    public static void main(String[] args) {
        // break문
        for (int i = 1; i < 6; i++) {
            if(i == 5) {
                break;
            }
            System.out.println(i);
        }

        System.out.println();

        // continue문
        for (int j = 1; j <6; j++) {
            if(j % 2 == 0) {
                continue;
            }
            System.out.println(j);
        }
    }
}
