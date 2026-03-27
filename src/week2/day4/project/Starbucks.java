package week2.day4.project;

public class Starbucks extends Cafe implements Orderable{

    Starbucks(String name) {
        super(name);
    }
    @Override
    void introduce() {
        System.out.println(getName() + "입니다. 다양한 음료를 즐겨보세요");
    }

    @Override
    public void order(String menu, int price) {
        System.out.println(menu + " " + price + "원 주문했습니다");
    }

}
