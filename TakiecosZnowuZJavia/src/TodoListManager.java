import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class TodoListManager extends JFrame {

    public TodoListManager() {
        setTitle("To-Do List Manager");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        TaskTableModel model = new TaskTableModel();
        JTable table = new JTable(model);

        table.getColumnModel().getColumn(1).setCellEditor(new DefaultCellEditor(new JCheckBox()));

        table.getColumnModel().getColumn(2).setCellRenderer(new PriorityRenderer());
        
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new GridLayout(2, 1, 5, 5));

        JButton addButton = new JButton("Dodaj Zadanie");
        JButton removeButton = new JButton("Usuń Wybrane");

        controlPanel.add(addButton);
        controlPanel.add(removeButton);

        addButton.addActionListener(e -> {
            String name = JOptionPane.showInputDialog("Nazwa zadania:");
            if (name == null || name.trim().isEmpty()) return;

            String[] priorities = {"Niski", "Średni", "Wysoki"};
            String priority = (String) JOptionPane.showInputDialog(
                    this, "Wybierz priorytet:", "Priorytet",
                    JOptionPane.PLAIN_MESSAGE, null, priorities, priorities[1]);

            if (priority != null) {
                model.addTask(new Task(name, false, priority));
            }
        });

        removeButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                model.removeTask(row);
            }
        });
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                controlPanel, new JScrollPane(table));

        splitPane.setDividerLocation(200);
        add(splitPane);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TodoListManager::new);
    }
}
