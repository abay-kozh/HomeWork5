package kz.kaznu.abay;

public class Cat extends Animal {
    public Cat(int speed, int stamina, String name, String status) {

        super(speed, stamina, name, status);

    }


    @Override
    public double swim(int distance){
        System.out.println("Кот не умеет плавать, из-за вас он утонул");
        stamina = 0;
        status = "Состояние усталости";
        return 0;
    }
}
