import java.io.File;
import java.io.IOException;

public class ConsoleMain {

    // разбор аргументов. поддерживаются все вар из задания:
    //   input.txt output.txt
    //   -i input.txt -o output.txt
    //   --input-file=input.txt --output-file=output.txt
    // при ошибке возвращает null
    public static InputArgs parseCmdArgs(String[] args) {
        InputArgs result = new InputArgs();

        for (int i = 0; i < args.length; i++) {
            String a = args[i];

            if (a.equals("-i") && i + 1 < args.length) {
                i++;
                result.inputFile = args[i];
            } else if (a.equals("-o") && i + 1 < args.length) {
                i++;
                result.outputFile = args[i];
            } else if (a.startsWith("--input-file=")) {
                result.inputFile = a.substring("--input-file=".length());
            } else if (a.startsWith("--output-file=")) {
                result.outputFile = a.substring("--output-file=".length());
            } else if (!a.startsWith("-")) {
                if (result.inputFile == null) {
                    result.inputFile = a;
                } else if (result.outputFile == null) {
                    result.outputFile = a;
                } else {
                    return null;   // лишний аргумент
                }
            } else {
                return null;   // неизвестный параметр
            }
        }

        if (result.inputFile == null || result.outputFile == null) {
            return null;
        }
        return result;
    }

    public static void main(String[] args) {
        InputArgs params = parseCmdArgs(args);
        if (params == null) {
            System.err.println("Ошибка: не указаны файлы.");
            System.err.println("Использование: java ConsoleMain -i input.txt -o output.txt");
            System.exit(1);
        }

        if (!new File(params.inputFile).exists()) {
            System.err.println("Ошибка: входной файл не найден: " + params.inputFile);
            System.exit(2);
        }

        try {
            int[][] data = ListsModule.readFile(params.inputFile);
            int[][] result = ListsModule.solve(data);
            ListsModule.writeFile(params.outputFile, result);
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: в файле есть не целое число.");
            System.exit(3);
        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода: " + e.getMessage());
            System.exit(4);
        }
    }
}