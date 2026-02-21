import java.util.*;

public class Main {
    /**Смещение при кодировании*/
    static int SHIFT = 1;
    /**Массив символов алфавита*/
    final static Character[] alphabet = {'\'', ',', '-', '.', 'а', 'б', 'в', 'г', 'д', 'е', 'ж', 'з', 'и', 'й', 'к',
            'л', 'м', 'н', 'о', 'п', 'р', 'с', 'т', 'у', 'ф', 'х', 'ц', 'ч', 'ш', 'щ', 'ъ', 'ы', 'ь', 'э', 'ю', 'я' };
    /**Хеш таблица со значениями для зашифровки*/
    static Map<Character, Character> shifr = new HashMap<>();
    /**Хеш таблица со значениями для расшифровки*/
    static Map<Character, Character> unshifr = new HashMap<>();

    public static void main(String[] args) {
        setShifr();
        if (args.length == 0) {
            printMenu();
        } else {
            if (args[0].equals("--h") || args[0].equals("--help")) {
                System.out.println("--mode/--m: режим работы программы: 0 - зашифровка, 1 - расшифровка");
                System.out.println("--offset/--o: задание сдвига шифрования: любое целое положительное число");
                System.out.println("--text/--t: текст шифрования");
            }
            if (args.length == 6) {
                Map<String, String> commands = new HashMap<>();
                for (int i = 0; i < 6; i += 2) {
                    if (isCommand(args[i]) && !commands.containsKey(args[i])) {
                        if (checkCommandArgs(args[i], args[i + 1])) {
                            commands.put(args[i], args[i + 1]);
                            continue;
                        }
                        break;
                    }
                    System.out.println("Неверные аргументы!");
                    break;
                }

                SHIFT = commands.containsKey("--offset") ?
                        Integer.parseInt(commands.get("--offset")) : Integer.parseInt(commands.get("--o"));
                int mode = commands.containsKey("--mode") ?
                        Integer.parseInt(commands.get("--mode")) : Integer.parseInt(commands.get("--m"));
                String text = commands.containsKey("--text") ?
                        commands.get("--text") : commands.get("--t");

                if (mode == 0) {
                    System.out.println("Вот ваш зашифрованный текст: " + encrypt(text));
                } else {
                    System.out.println("Вот ваш зашифрованный текст: " + decrypt(text));
                }
                return;
            }
            System.out.println("Не хватает аргументов или значений!");
        }
    }

    /**
     * Метод проверки корректности аргументов командной строки
     * @param command аргумент командной строки
     * @return {@code true} если данная команда существует, иначе {@code false}
     */
    static boolean isCommand(String command) {
        return command.equals("--m") || command.equals("--mode") || command.equals("--offset")
                || command.equals("--o") || command.equals("--text") || command.equals("--t");
    }

    /**
     * Метод проверки корректности значения аргумента командной строки
     * @param comm аргумент командной строки
     * @param arg Значение аргумента командной строки
     * @return {@code true} если значение соответствует допустимым диапазонам, иначе {@code false}
     */
    static boolean checkCommandArgs(String comm, String arg) {
        switch (comm) {
            case "--m":
            case "--mode":
                try {
                    int mode = Integer.parseInt(arg);
                    if (mode < 0 || mode > 1){
                        throw new InputException("Указанный режим должен быть равен 0 или 1!");
                    }
                    return true;
                } catch(InputException e) {
                    System.out.println(e.getMessage());
                    return false;
                }

            case "--o":
            case "--offset":
                try {
                    int offset = Integer.parseInt(arg);
                    if (offset < 0){
                        throw new InputException("Смещение должно быть больше нуля!");
                    }
                    return true;
                } catch(InputException e) {
                    System.out.println(e.getMessage());
                    return false;
                }

            case "--t":
            case "--text":
                try {
                    if (arg.isBlank()) {
                        throw new InputException("Текст должен содержать в себе хотя бы один символ!");
                    }
                    return true;
                } catch (InputException e) {
                    System.out.println(e.getMessage());
                    return false;
                }
        }
        return false;
    }

    /**
     * Метод, который заполняет хеш-таблицу для зашифровки текста
     */
    static void setShifr(){
        shifr.clear();
        unshifr.clear();
        for (Character c: alphabet){
            int index = Arrays.binarySearch(alphabet, c);
            shifr.put(c, alphabet[(index + SHIFT) % alphabet.length]);
            unshifr.put(c, alphabet[(index + (alphabet.length - SHIFT)) % alphabet.length]);
        }
    }

    /**
     * Метод зашифровывания текста
     * @param text Текст, который нужно зашифровать
     * @return {@code result} - Зашифрованный текст
     */
    static String encrypt(String text){
        String result = "";
        for (Character c: text.toCharArray()){
            if (c != ' '){
                result += shifr.get(c);
            } else {
                result += c;
            }
        }
        return result;
    }

    /**
     * Метод расшифровывания текста
     * @param text Текст, который нужно расшифровать
     * @return {@code result} - Расшифрованный текст
     */
    static String decrypt(String text){
        String result = "";
        for (Character c: text.toCharArray()){
            if (c != ' '){
                result += unshifr.get(c);
            } else {
                result += c;
            }
        }
        return result;
    }

    /**
     * Метод, выводящая меню и позволяющая пользователю взаимодействовать с программой
     */
    static void printMenu(){
        Scanner sc = new Scanner(System.in);
        String text = "";
        while (true) {
            System.out.println("Выберете действие:");
            System.out.println("1. Зашифровать текст");
            System.out.println("2. Расшифровать текст");
            System.out.println("3. Задать сдвиг шифрования");
            System.out.println("4. Выход");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("Введите текст для шифрования");
                    text = sc.nextLine();
                    System.out.println("Зашифрованный текст:\n" + encrypt(text));
                    break;

                case 2:
                    System.out.println("Введите текст для расшифрования");
                    text = sc.nextLine();
                    System.out.println("Расшифрованный текст:\n" + decrypt(text));
                    break;

                case 3:
                    System.out.println("Введите новое смещение");
                    int shift = sc.nextInt();
                    if (shift < 0 || shift > alphabet.length){
                        System.out.println("Неверное значение смещения");
                        continue;
                    }
                    SHIFT = shift;
                    setShifr();
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Неизвестная операция");
                    break;
            }
        }
    }
}
