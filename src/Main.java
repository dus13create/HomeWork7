//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // task 1
        System.out.println("Задача 1");
        int firstFriday = 1;
        for (int dayNumber = 1; dayNumber <= 31; dayNumber++) {
            if ((dayNumber - firstFriday) % 7 == 0) {
                System.out.println("Сегодня пятница " + dayNumber + "-е число. Необходимо подготовить отчет");
            }
        }
        // task 2.1
        System.out.println("Задача 2.1");
        int distanceTraveled = 0;
        int distance = 42195;
        do {
            System.out.println("Держитесь! Осталось " + (distance - distanceTraveled) + " метров");
            distanceTraveled = distanceTraveled + 500;
        }
        while (distanceTraveled < 42195);
        // task 2.2
        System.out.println("Задача 2.2");
        for (distanceTraveled = 0; distanceTraveled <= 42195; distanceTraveled = distanceTraveled + 500) {
            System.out.println("Держитесь! Осталось " + (distance - distanceTraveled) + " метров");
        }
// task 3.1
        System.out.println("Задача 3.1");
        int day = 0;
        int amount = 1000;
        while (amount > 0) {
            day++;
            if (day % 5 == 0) {
                continue;
            }
            amount -= 100;
        }
        System.out.println("Вы можете оставить свой автомобиль на " + day + " дней");
        // task 3.2
        System.out.println("Задача 3.2");
        for (; amount > 0; day++) {
            if (day % 5 == 0) {
                continue;
            }
            amount -= 100;
        }
        System.out.println("Вы можете оставить свой автомобиль на " + day + " дней");
        // task 4
        System.out.println("Задача 4");
        int month = 0;
        double total = 0;
        int monthContribution = 15000;
        while (true) {
            if (month > 0 && month % 6 == 0) {
                total = total + total * 0.07;
            }
            total = total + monthContribution;
            month++;
            total = Math.round(total * 100.0) / 100.0;
            System.out.println("Месяц " + month + " Сумма " + total);
            if (total > 12000000) {
                break;
            }
        }
        // task 5
        System.out.println("Задача 5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge <= 100 && overheats <= 3) {
            minute++;
            charge += 2;
            if (minute % 10 == 0) {
                overheats++;
                minute += 2;
                System.out.println("Устройство перегрелось");
                continue;
            }
            if (overheats == 3) {
                System.out.println("Зарядка устойства прекращена из-за перегрева");
            break;}
                    }
        System.out.println("Время зарядки составило " + minute + " минут");

    }
}


