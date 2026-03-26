package week1.day2;

import java.util.Scanner;

public class Project {
    public static void main(String[] args) {
        Scanner bmi = new Scanner(System.in);

        System.out.print("몸무게를 입력해주세요(kg): ");
        double weight = bmi.nextDouble();

        System.out.print("키를 입력해주세요(m): ");
        double height = bmi.nextDouble();

        System.out.println("BMI: " + weight / height / height);
    }
}
