package kz.kaznu.abay;

public class Animal {
    int speed;
    int stamina;
    String name;
    String status;

    public Animal(int speed, int stamina, String name, String status){
        this.speed = speed;
        this.stamina = stamina;
        this.name = name;
        this.status = status;
    }

    //Выводим метод бега для животного
    public double run(int distance){
        double time = (double) distance/speed;
        stamina = stamina - distance;
        if (stamina <= 0){
            status = "Состояние усталости";
            stamina = 0;
            System.out.println("оставшееся выносливость = " + stamina);
            System.out.println("Время на пробег дистанции = " + time);
            return(-1);
        }
        System.out.println("оставшееся выносливость = " + stamina);
        System.out.println("Время на пробег дистанции = " + time);
        return(time);
    }

    //Метод для плавания животного
    public double swim(int distance){
        double time = (double) distance/speed;
        stamina = stamina - distance;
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

    //Метод по выводу информации
    public void info(){
        System.out.println("Осталось выносливости = " + stamina);
        if (!(status.equals("Состояние усталости"))){
            System.out.println(name + " в нормальном состоянии");
        } else {
            System.out.println(status);
        }
    }
}
