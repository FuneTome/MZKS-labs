import java.io.File;
import java.io.IOException;
import java.util.*;

public class Main {
    /**Массив символов алфавита*/
    final static Character[] alphabet = {'\'', ',', '-', '.', 'а', 'б', 'в', 'г', 'д', 'е', 'ж', 'з', 'и', 'й', 'к',
            'л', 'м', 'н', 'о', 'п', 'р', 'с', 'т', 'у', 'ф', 'х', 'ц', 'ч', 'ш', 'щ', 'ъ', 'ы', 'ь', 'э', 'ю', 'я' };
    static Map<Character, Integer> alphabetMap = new HashMap<Character, Integer>();
    static Map<Integer, Character> reverseAlphabetMap = new HashMap<Integer, Character>();

    public static void main(String[] args) {
        setAlphabet();
        if (args.length == 0) {
            printMenu();
        } else {
            if (args[0].equals("--h") || args[0].equals("--help")) {
                System.out.println("--mode/--m: режим работы программы: 0 - зашифровка, 1 - расшифровка");
                System.out.println("--offset/--o: задание сдвига шифрования: любое целое положительное число");
                System.out.println("--text/--t: текст шифрования");
            } else if (args[0].equals("--v") || args[0].equals("--view")){
                printTable();
            } else if (args.length == 4) {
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
        return command.equals("--m") || command.equals("--mode") || command.equals("--text") || command.equals("--t");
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

    static void setAlphabet(){
        File file = new File("table.txt");
        try {
            if (!file.exists()) {
                int i = 0;
                Set<Integer> set = getSet();
                for (Integer el : set) {
                    alphabetMap.put(alphabet[i], el);
                    reverseAlphabetMap.put(el, alphabet[i++]);
                }
            } else {
                Scanner sc = new Scanner(file);
                while (sc.hasNextLine()) {
                    String[] line = sc.nextLine().split(" ");
                    alphabetMap.put(line[0].charAt(0), Integer.parseInt(line[1]));
                    reverseAlphabetMap.put(Integer.parseInt(line[1]), line[0].charAt(0));
                }
            }
            alphabetMap.put(' ', 0);
            reverseAlphabetMap.put(0, ' ');
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static Set<Integer> getSet() {
        Random random = new Random();
        int setSize = 0;
        Set<Integer> set = new HashSet<Integer>();
        for (int i = 0; i < alphabet.length; i++) {
            while (set.size() == setSize) {
                set.add(random.nextInt(90) + 10);
            }
            setSize++;
        }
        return set;
    }

    static String encrypt(String text) {
        StringBuilder encrypted = new StringBuilder();
        for (char c : text.toCharArray()) {
            encrypted.append(alphabetMap.get(c));
            encrypted.append(" ");
        }
        return encrypted.toString();
    }

    static String decrypt(String text) {
        String[] split = text.split(" ");
        String result = "";
        for (String s : split) {
            result += reverseAlphabetMap.get(Integer.parseInt(s));
        }
        return result;
    }

    static void printTable(){
        for (Map.Entry<Character, Integer> entry : alphabetMap.entrySet()) {
            System.out.println("Символ -> " + entry.getKey() + " Значение -> " + entry.getValue());
        }
    }

    static void printMenu(){
        Scanner sc = new Scanner(System.in);
        String text = "";
        while (true) {
            System.out.println("Выберете действие:");
            System.out.println("1. Зашифровать текст");
            System.out.println("2. Расшифровать текст");
            System.out.println("3. Вывести таблицу замены");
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
                    printTable();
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
