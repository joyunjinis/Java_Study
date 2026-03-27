package week2.day4;

public class Main {
    public static void main(String[] args){
        // 부모 타입으로 자식 객체를 담을수 있음
        Animal dog = new Dog();
        Animal cat = new Cat();

        dog.sound();
        cat.sound();

        // instanceof
        // 실제로 이 타입에 이 객체가 있는지
        if (dog instanceof Dog) {
            System.out.println("강아지가 맞음!");
        }
        if (cat instanceof Cat) {
            System.out.println("고양이가 맞음!");
        }
    }
}
