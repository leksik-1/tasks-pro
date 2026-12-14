import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class t11 {

    // прописная
    static boolean isUpper(char c) {
        return (c >= 'A' && c <= 'Z') || (c >= 'А' && c <= 'Я') || c == 'Ё';
    }

    // строчная
    static boolean isWordChar(char c) {
        boolean latin = (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
        boolean rus = (c >= 'А' && c <= 'я') || c == 'Ё' || c == 'ё';
        boolean digit = c >= '0' && c <= '9';
        return latin || rus || digit;
    }

    // проверка аббревиатуры
    static boolean isAbbreviation(String word) {
        if (word.length() < 2 || word.length() > 6) {
            return false; 
        }
        for (int i = 0; i < word.length(); i++) {
            if (!isUpper(word.charAt(i))) {
                return false; 
            }
        }
        return true;
    }

    // список всех аббревиатур
    public static List<String> findAbbreviations(String text) {
        List<String> result = new ArrayList<>();
        StringBuilder word = new StringBuilder();

        for (int i = 0; i <= text.length(); i++) {
            char c = (i < text.length()) ? text.charAt(i) : ' ';

            if (isWordChar(c)) {
                word.append(c);
            } else {
                if (isAbbreviation(word.toString())) {
                    result.add(word.toString());
                }
                word.setLength(0);
            }
        }

        return result;
    }

    // Запускает один тест и печатает вход, результат и вердикт
    static void test(int number, String text, String... expected) {
        List<String> actual = findAbbreviations(text);
        List<String> exp = Arrays.asList(expected);
        System.out.println("Тест " + number + ": \"" + text + "\"");
        System.out.println("  результат: " + actual);
        System.out.println("  ожидалось: " + exp + (actual.equals(exp) ? "  -> OK" : "  -> ОШИБКА"));
    }

    public static void main(String[] args) {
        System.out.println("=== автомат тесты ===");
        test(1, "Студенты ВГУ изучают Java и ООП на ФКН.", "ВГУ", "ООП", "ФКН");
        test(2, "");   // пустой текст
        test(3, "A AB ABCDEF ABCDEFG", "AB", "ABCDEF");   // границы длины 
        test(4, "НАТО,ООН;США-РФ", "НАТО", "ООН", "США", "РФ");   // разделители
        test(5, "ВГУ-2024 ВГУ2024", "ВГУ");   // с разделителем и без
        test(6, "ПрИвет ЁЖ", "ЁЖ");   // Ё и заглавная

        System.out.println();
        System.out.println("=== ваш текст ===");
        Scanner sc = new Scanner(System.in);
        System.out.print("введите текст: ");
        String text = sc.nextLine();
        System.out.println("аббревиатуры: " + findAbbreviations(text));
    }
}