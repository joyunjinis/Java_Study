package week2.day3;

public class Main {
    public static void main(String[] args) {
        Circles c = new Circles();
        Retangle r = new Retangle();

        c.draw();
        r.draw();

        System.out.println();

        Circle c1 = new Circle();
        c1.color = "빨강색";
        c1.printColor();
        c1.draw();
    }
}
