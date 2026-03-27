package week2.day4.project;

public abstract class Cafe {
    private String name;

    Cafe(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    void open() {
        System.out.println(name + " 가게가 오픈했습니다.");
    }

    abstract void introduce();
}
