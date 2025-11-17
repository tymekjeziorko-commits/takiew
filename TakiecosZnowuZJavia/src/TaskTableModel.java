import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

class TaskTableModel extends AbstractTableModel {
    private final String[] columns = {"Nazwa", "Status", "Priorytet"};
    private final List<Task> tasks = new ArrayList<>();

    public void addTask(Task t) {
        tasks.add(t);
        fireTableRowsInserted(tasks.size() - 1, tasks.size() - 1);
    }

    public void removeTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
            fireTableRowsDeleted(index, index);
        }
    }

    @Override
    public int getRowCount() {
        return tasks.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Task t = tasks.get(rowIndex);
        switch (columnIndex) {
            case 0: return t.getName();
            case 1: return t.isCompleted();
            case 2: return t.getPriority();
        }
        return null;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return true; // Pozwalamy na edycję wszystkich pól
    }

    @Override
    public void setValueAt(Object value, int row, int col) {
        Task t = tasks.get(row);
        switch (col) {
            case 0:
                t.setName((String) value);
                break;
            case 1:
                t.setCompleted((Boolean) value);
                break;
            case 2:
                t.setPriority((String) value);
                break;
        }
        fireTableCellUpdated(row, col);
    }

    @Override
    public Class<?> getColumnClass(int col) {
        if (col == 1) return Boolean.class;
        return String.class;
    }
}
