package kz.kaznu.abay;

public class MainApp {
    public static void main(String[] args){
        Dog dog = new Dog(5,50,"Бобик","Пока все нормально");
        Cat cat = new Cat(2,20,"Эрик","Пока все нормально");
        Horse horse = new Horse(10,100,"Нурсултан","Пока все нормально");

        dog.run(40);
        dog.swim(40);

        cat.run(30);
        cat.swim(50);

        horse.run(10);
        horse.swim(60);

        System.out.println();
        dog.info();
        System.out.println();
        cat.info();
        System.out.println();
        horse.info();
    }
}
