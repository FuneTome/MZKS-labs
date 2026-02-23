import java.time.LocalTime;
import java.util.Scanner;

import static java.time.Duration.between;

/**
 * Главный класс программы для сравнения алгоритмов факторизации:
 * перебор возможных делителей и метод Ферма.
 */
public class Main {
    /**
     * Точка входа в программу.
     * Поддерживает аргументы командной строки:
     * --mode (-m) 0 или 1 (0 - перебор делителей, 1 - метод Ферма)
     * --number (-n) целое неотрицательное число для факторизации
     * Если аргументы не заданы, запускается интерактивное меню.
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
                        PosibleDivisors pd = new PosibleDivisors(number);
                        time1 = LocalTime.now();
                        pd.possibleDivisors();
                        time2 = LocalTime.now();

                        System.out.println("Posible Divisors time: "+ between(time1, time2).getNano() / 1_000_000 + " milliseconds");
                        break;
                    case 1:
                        Ferma ferma = new Ferma(number);
                        time1 = LocalTime.now();
                        ferma.algFerma();
                        time2 = LocalTime.now();

                        System.out.println("Ferma time: "+ between(time1, time2).getNano() / 1_000_000 + " milliseconds");
                        break;
                }
            } else {
                System.out.println("Invalid arguments");
            }
        }
    }

    /**
     * Выводит интерактивное меню для выбора алгоритма и ввода числа.
     * После выполнения факторизации выводит время работы алгоритма.
     */
    static void printMenu(){
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Posible Divisors");
        System.out.println("2. Ferma");
        System.out.println("Select an action:");
        long number;
        LocalTime time1, time2;
        switch (sc.nextInt()){
            case 1:
                System.out.println("Enter number:");
                number = sc.nextLong();
                PosibleDivisors pd = new PosibleDivisors(number);
                time1 = LocalTime.now();
                pd.possibleDivisors();
                time2 = LocalTime.now();

                System.out.println("Posible Divisors time: "+ between(time1, time2).getNano() / 1_000_000 + " milliseconds");
                break;
            case 2:
                System.out.println("Enter number:");
                number = sc.nextLong();
                Ferma ferma = new Ferma(number);
                time1 = LocalTime.now();
                ferma.algFerma();
                time2 = LocalTime.now();

                System.out.println("Ferma time: "+ between(time1, time2).getNano() / 1_000_000 + " milliseconds");
                break;
            default:
                System.out.println("Invalid action");
        }
    }
}
