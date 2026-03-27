package week2.day1.project;

public class Project {
    public static void main(String[] args) {
        Phone p1 = new Phone("애플", " 아이폰 16",  30);
        p1.call("조윤진");
        p1.charge();
        p1.info();

        System.out.println();

        Phone p2 = new Phone("삼성", " 갤럭시 S25",  60);
        p2.call("아무개");
        p2.charge();
        p2.info();
    }
}
