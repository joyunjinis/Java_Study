package week2.day2;

public class Person {
    // 외부에서 직접 접근 불가 -> 같은 클래스 안에서만 접근 가능
    private String name;
    private int age;

    // getter -> 값 넣기
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age > 0) {
            this.age = age;
        }
    }
}
