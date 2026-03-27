package week2.day2.project;

public class Development extends Employee {
    String language;
    Development(String name, String language) {
        super(name);
        this.language = language;

    }

    @Override
    void work() {
        System.out.println(getName() + "이 " + language + " 로 개발한다");
    }
}
