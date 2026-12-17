import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class GuiMain extends JFrame {

    private final JTable inTable = new JTable(newModel(3, 5));   // входные данные
    private final JTable outTable = new JTable(newModel(3, 5));   // результат

    public GuiMain() {
        super("Задача 9, вариант 4: uniq");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton openBtn = new JButton("Открыть файл");
        JButton addRowBtn = new JButton("Добавить строку");
        JButton addColBtn = new JButton("Добавить столбец");
        JButton runBtn = new JButton("Выполнить uniq");
        JButton saveBtn = new JButton("Сохранить результат");

        JPanel buttons = new JPanel();
        buttons.add(openBtn);
        buttons.add(addRowBtn);
        buttons.add(addColBtn);
        buttons.add(runBtn);
        buttons.add(saveBtn);

        JScrollPane inScroll = new JScrollPane(inTable);
        inScroll.setBorder(BorderFactory.createTitledBorder("Входные списки (одна строка = один список)"));
        JScrollPane outScroll = new JScrollPane(outTable);
        outScroll.setBorder(BorderFactory.createTitledBorder("Результат"));

        JPanel center = new JPanel(new GridLayout(2, 1));
        center.add(inScroll);
        center.add(outScroll);

        add(buttons, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);

        openBtn.addActionListener(e -> openFile());
        addRowBtn.addActionListener(e -> ((DefaultTableModel) inTable.getModel()).addRow(new Object[0]));
        addColBtn.addActionListener(e -> {
            DefaultTableModel m = (DefaultTableModel) inTable.getModel();
            m.addColumn(m.getColumnCount() + 1);
        });
        runBtn.addActionListener(e -> run());
        saveBtn.addActionListener(e -> saveFile());

        setSize(750, 520);
        setLocationRelativeTo(null);
    }

    // ф-ции для JTable 

    // пустая модель таблицы с заголовками столбцов 1, 2, 3...
    private static DefaultTableModel newModel(int rows, int cols) {
        Object[] names = new Object[cols];
        for (int j = 0; j < cols; j++) {
            names[j] = j + 1;
        }
        return new DefaultTableModel(names, rows);
    }

    // двумерный массив -> отображение в JTable
    // строки разной длины: короткие строки добиваются пустыми ячейками
    public static void fillTable(JTable table, int[][] data) {
        int width = 1;
        for (int[] row : data) {
            if (row.length > width) {
                width = row.length;
            }
        }
        DefaultTableModel model = newModel(data.length, width);
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                model.setValueAt(data[i][j], i, j);
            }
        }
        table.setModel(model);
    }

    // JTable -> двумерный массив. пустые ячейки пропускаются
    public static int[][] readTable(JTable table) {
        if (table.isEditing()) {
            table.getCellEditor().stopCellEditing();   // завершаем редакт ячейки
        }
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        int[][] data = new int[model.getRowCount()][];

        for (int i = 0; i < model.getRowCount(); i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j < model.getColumnCount(); j++) {
                Object cell = model.getValueAt(i, j);
                String text = (cell == null) ? "" : cell.toString().trim();
                if (!text.isEmpty()) {
                    row.add(Integer.parseInt(text));
                }
            }
            data[i] = ListsModule.listToRow(row);
        }
        return data;
    }

    // действия кнопок 

    private void openFile() {
        JFileChooser chooser = new JFileChooser(".");
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        try {
            int[][] data = ListsModule.readFile(chooser.getSelectedFile().getPath());
            fillTable(inTable, data);
        } catch (IOException | NumberFormatException ex) {
            showError("Не удалось прочитать файл: " + ex.getMessage());
        }
    }

    private void run() {
        try {
            int[][] data = readTable(inTable);
            fillTable(outTable, ListsModule.solve(data));
        } catch (NumberFormatException ex) {
            showError("В таблице должны быть только целые числа.");
        }
    }

    private void saveFile() {
        JFileChooser chooser = new JFileChooser(".");
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        try {
            int[][] data = readTable(outTable);
            ListsModule.writeFile(chooser.getSelectedFile().getPath(), data);
        } catch (IOException | NumberFormatException ex) {
            showError("Не удалось сохранить: " + ex.getMessage());
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Ошибка", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GuiMain().setVisible(true));
    }
}