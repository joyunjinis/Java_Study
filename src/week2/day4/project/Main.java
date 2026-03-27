package week2.day4.project;

public class Main {
    public static void main(String[] args){
        Cafe[] cafes = {new Starbucks("스타벅스"), new Ediya("이디야")};

        for(Cafe c: cafes) {
            c.open();
            c.introduce();

            if (c instanceof Starbucks) {
                System.out.println("스타벅스 쿠폰 적용");
            }
        }

    }

}
