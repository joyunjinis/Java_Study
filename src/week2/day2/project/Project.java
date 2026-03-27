package week2.day2.project;

public class Project {
    public static void main(String[] args) {
        Development d = new Development("조윤진", "Java");
        d.work();
        d.setSalary(500000);
        System.out.println("변경된 금액: " + d.getSalary());
    }
}
