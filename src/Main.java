//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Задача N1
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
        //Задача N2
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
        //Задача N3
        for (int i = 0; i <= 17; i = i + 2) {
            System.out.println(i);
        }
        //Задача N4
        for (int i = 10; i >= -10; i--) {
            System.out.println(i);
        }
        //Задача N5
        for (int i = 1904; i <= 2094; i = i + 4) {
            System.out.println(i + " год является високосным");
        }
        //Задача N6
        for (int i = 7; i <= 98; i = i + 7) {
            System.out.println(i);
        }
        // Задание N7
        for (int i = 1; i <= 512; i = i * 2) {
            System.out.println(i);
        }
        // Задание N8
        int s = 29000;
        int t = 0;
        for(int i = 1; i <= 12; i++) {
            t = t + s;
            System.out.println("Месяц " + i + ", Сумма накоплений равна " + t + " рублей");
        }
        // Задача N9
        int sa = 29000;
        int to = 0;
        for (int i = 1; i <= 12; i++) {
            to = to + to / 100;
            to = to + sa;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + to + " рублей");

        }
        //Задача N10
        int iI = 2;
        for (int i = 1; i <= 10; i++) {
            int r = i * iI;
            System.out.println(iI + " * " + i + " = " + r);
        }

    }
}