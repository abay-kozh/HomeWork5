package kz.kaznu.abay;

public class Horse extends Animal {
    public Horse(int speed, int stamina, String name, String status) {

        super(speed, stamina, name, status);
    }

    @Override
    public double swim(int distance){
        double time = (double) distance/speed;
        stamina = stamina - (distance * 4);
        if (stamina <= 0){
            status = "Состояние усталости";
            stamina = 0;
            System.out.println("оставшееся выносливость = " + stamina);
            System.out.println("Время на проплыв дистанции = " + time);
            return(-1);
        }
        System.out.println("оставшееся выносливость = " + stamina);
        System.out.println("Время на проплыв дистанции = " + time);
        return(time);
    }
}
