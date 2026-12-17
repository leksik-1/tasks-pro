import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class ListsModule {

    // позиция value в списке или -1, если его там нет
    public static int indexOf(List<Integer> list, int value) {
        int index = 0;
        for (Integer v : list) {
            if (v == value) {
                return index;
            }
            index++;
        }
        return -1;
    }

    // новый список: числа из list по одному разу, в порядке появления
    public static List<Integer> uniq(List<Integer> list) {
        List<Integer> result = new ArrayList<>();
        for (Integer v : list) {
            if (indexOf(result, v) == -1) {
                result.add(v);
            }
        }
        return result;
    }

    // вспомогат ф-ции

    // строка из файла "3 1 2" -> массив {3, 1, 2}. пустая строка -> пустой массив
    private static int[] parseLine(String line) {
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            return new int[0];
        }
        String[] parts = trimmed.split("\\s+");
        int[] row = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            row[i] = Integer.parseInt(parts[i]);
        }
        return row;
    }

    // массив -> список
    public static List<Integer> rowToList(int[] row) {
        List<Integer> list = new ArrayList<>();
        for (int x : row) {
            list.add(x);
        }
        return list;
    }

    // список -> массив
    public static int[] listToRow(List<Integer> list) {
        int[] row = new int[list.size()];
        int i = 0;
        for (Integer v : list) {
            row[i] = v;
            i++;
        }
        return row;
    }

    // применяет uniq к кажд строке двумерного массива
    public static int[][] solve(int[][] data) {
        int[][] result = new int[data.length][];
        for (int i = 0; i < data.length; i++) {
            result[i] = listToRow(uniq(rowToList(data[i])));
        }
        return result;
    }

    // работа с файлами

    // читает файл: каждая строка файла = одна строка двумерного массива
    public static int[][] readFile(String fileName) throws IOException {
        List<int[]> rows = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                rows.add(parseLine(line));
            }
        }
        int[][] data = new int[rows.size()][];
        int i = 0;
        for (int[] row : rows) {
            data[i] = row;
            i++;
        }
        return data;
    }

    // записывает двумерный массив: кажд строка массива = строка файла
    public static void writeFile(String fileName, int[][] data) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (int[] row : data) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < row.length; i++) {
                    if (i > 0) {
                        sb.append(' ');
                    }
                    sb.append(row[i]);
                }
                writer.println(sb);
            }
        }
    }
}