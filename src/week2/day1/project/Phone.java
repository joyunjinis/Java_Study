package week2.day1.project;

public class Phone {
    String brand;
    String model;
    int battery;

    Phone (String brand, String model, int battery) {
        this.brand = brand;
        this.model = model;
        this.battery = battery;
    }

    void call(String name) {
        System.out.println(name + "에게 전화중");
    }

    void charge() {
        battery += 20;
        System.out.println("충전중 ... 배터리 " + battery + "%");
    }

    void info() {
        System.out.println(brand + model + battery);
    }
}
