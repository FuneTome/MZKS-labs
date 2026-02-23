import java.time.LocalTime;
import java.util.Scanner;

import static java.time.Duration.between;

/**
 * Главный класс программы для нахождения простых чисел (решето Эратосфена)
 * и проверки чисел на совершенство.
 * Поддерживает аргументы командной строки и интерактивный режим.
 */
public class Main {
    /**
     * Точка входа в программу.
     * Если аргументы не заданы, запускает интерактивное меню.
     * Ожидаемые аргументы:
     * --mode (-m) 0 или 1 (0 - решето Эратосфена, 1 - проверка совершенного числа)
     * --number (-n) целое положительное число
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            while (true){
                printMenu();
            }
        } else {
            if (args.length == 4) {
                long number = -1;
                int mode = -1;
                for (int i = 0; i < args.length; i += 2) {
                    switch (args[i]) {
                        case "--mode":
                        case "-m":
                            if (args[i + 1].equals("0") || args[i + 1].equals("1")){
                                mode = Integer.parseInt(args[i + 1]);
                            } else {
                                System.out.println("Invalid mode number");
                            }
                            break;
                        case "--number":
                        case "-n":
                            if (Long.parseLong(args[i + 1]) >= 0){
                                number = Long.parseLong(args[i + 1]);
                            } else {
                                System.out.println("Invalid number");
                            }
                            break;
                        default:
                            System.out.println("Invalid mode");
                            return;
                    }
                }
                LocalTime time1, time2;
                switch (mode) {
                    case 0:
                        Eratosfen er = null;
                        try {
                            er = new Eratosfen(number);
                        } catch (IllegalAccessError e) {
                            System.out.println(e.getMessage());
                        }
                        time1 = LocalTime.now();
                        er.eratosfenAlg();
                        time2 = LocalTime.now();

                        System.out.println("Eratosen time: "+ between(time1, time2).getNano() / 1_000_000 + " milliseconds");
                        er.printPrime();
                        break;
                    case 1:
                        time1 = LocalTime.now();
                        try {
                            PerfectNumber.isPerfect(number);
                        } catch (IllegalAccessError e) {
                            System.out.println(e.getMessage());
                        }
                        time2 = LocalTime.now();

                        System.out.println("Perfect Numbers time: "+ between(time1, time2).getNano() / 1_000_000 + " milliseconds");
                        break;
                }
            } else {
                System.out.println("Invalid arguments");
            }
        }
    }

    /**
     * Выводит интерактивное меню и обрабатывает выбор пользователя.
     * Доступные действия:
     * 1 - запустить решето Эратосфена для введённого числа
     * 2 - проверить, является ли введённое число совершенным
     */
    static void printMenu(){
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Eratosfen");
        System.out.println("2. Perfect Number");
        System.out.println("Select an action:");
        long number;
        LocalTime time1, time2;
        switch (sc.nextInt()){
            case 1:
                System.out.println("Enter number:");
                number = sc.nextLong();
                Eratosfen er = null;
                try {
                    er = new Eratosfen(number);
                } catch (IllegalAccessError e) {
                    System.out.println(e.getMessage());
                }
                time1 = LocalTime.now();
                er.eratosfenAlg();
                time2 = LocalTime.now();
                er.printPrime();
                System.out.println("Eratosfen time: "+ between(time1, time2).getNano() / 1_000_000 + " milliseconds");
                break;
            case 2:
                System.out.println("Enter number:");
                number = sc.nextLong();
                time1 = LocalTime.now();
                try {
                    PerfectNumber.isPerfect(number);
                } catch (IllegalAccessError e) {
                    System.out.println(e.getMessage());
                }
                time2 = LocalTime.now();

                System.out.println("Perfect Numbers time: "+ between(time1, time2).getNano() / 1_000_000 + " milliseconds");
                break;
            default:
                System.out.println("Invalid action");
        }
    }
}
