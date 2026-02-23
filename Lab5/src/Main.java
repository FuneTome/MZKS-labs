import java.io.IOException;
import java.time.LocalTime;
import java.util.Scanner;

import static java.time.Duration.between;

public class Main {

    /**
     * Точка входа в программу.
     * Если аргументы не заданы, запускает интерактивное меню.
     * Ожидаемые аргументы: --mode (-m) 0, 1 или 2 (0 - Эйлер, 1 - Евклид, 2 - китайская теорема).
     * Для режима 0 также требуется ввод числа с клавиатуры,
     * для режима 1 - двух чисел,
     * для режима 2 - двух строк (делители и остатки).
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            while (true) {
                printMenu();
            }
        } else {
            if (args.length == 2) {
                Scanner sc = new Scanner(System.in);
                int mode = -1;
                if (args[1].equals("0") || args[1].equals("1") || args[1].equals("2")) {
                    mode = Integer.parseInt(args[1]);
                } else {
                    System.out.println("Invalid mode number");
                }
                LocalTime time1, time2;
                switch (mode) {
                    case 0:
                        System.out.print("Enter a number: ");
                        long number = sc.nextLong();
                        time1 = LocalTime.now();
                        Euler.EulerFunction(number);
                        time2 = LocalTime.now();

                        System.out.println("Euler time: " + between(time1, time2).getNano() / 1_000_000 + " milliseconds");
                        break;
                    case 1:
                        System.out.print("Enter two numbers: ");
                        long a = sc.nextLong();
                        long b = sc.nextLong();
                        time1 = LocalTime.now();
                        long[] res = Evklid.extendedGcdRec(a, b);
                        time2 = LocalTime.now();
                        System.out.println(a + " * " + res[1] + " + " + b + " * " + res[2] + " = " + res[0]);

                        System.out.println("Evklid time: " + between(time1, time2).getNano() / 1_000_000 + " milliseconds");
                        break;

                    case 2:
                        try {
                            ChinaTeorem ct = new ChinaTeorem(sc);
                            time1 = LocalTime.now();
                            System.out.println("Result = " + ct.ChinaTeoremAlg());
                            time2 = LocalTime.now();
                            System.out.println("China Teorem time: " + between(time1, time2).getNano() / 1_000_000 + " milliseconds");
                        } catch (IOException exception) {
                            System.out.println(exception.getMessage());
                        }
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
     * 1 - функция Эйлера
     * 2 - расширенный алгоритм Евклида
     * 3 - китайская теорема об остатках
     */
    static void printMenu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Euler");
        System.out.println("2. Evklid");
        System.out.println("3. China Teorem");
        System.out.println("Select an action:");
        long number;
        LocalTime time1, time2;
        switch (sc.nextInt()) {
            case 1:
                System.out.print("Enter a number: ");
                number = sc.nextLong();
                time1 = LocalTime.now();
                Euler.EulerFunction(number);
                time2 = LocalTime.now();

                System.out.println("Euler time: " + between(time1, time2).getNano() / 1_000_000 + " milliseconds");
                break;
            case 2:
                System.out.print("Enter two numbers: ");
                long a = sc.nextLong();
                long b = sc.nextLong();
                time1 = LocalTime.now();
                long[] res = Evklid.extendedGcdRec(a, b);
                time2 = LocalTime.now();
                System.out.println(a + " * " + res[1] + " + " + b + " * " + res[2] + " = " + res[0]);

                System.out.println("Evklid time: " + between(time1, time2).getNano() / 1_000_000 + " milliseconds");
                break;
            case 3:
                try {
                    sc.nextLine();
                    ChinaTeorem ct = new ChinaTeorem(sc);
                    time1 = LocalTime.now();
                    System.out.println("Result = " + ct.ChinaTeoremAlg());
                    time2 = LocalTime.now();
                    System.out.println("China Teorem time: " + between(time1, time2).getNano() / 1_000_000 + " milliseconds");
                } catch (IOException exception) {
                    System.out.println(exception.getMessage());
                }
                break;
            default:
                System.out.println("Invalid action");
        }
    }
}