import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;


class Task {
    private String name;
    private boolean completed;
    private String priority;

    public Task(String name, boolean completed, String priority) {
        this.name = name;
        this.completed = completed;
        this.priority = priority;
    }

    public String getName() { return name; }
    public boolean isCompleted() { return completed; }
    public String getPriority() { return priority; }

    public void setName(String name) { this.name = name; }
    public void setCompleted(boolean completed) { this.completed = completed; }
    public void setPriority(String priority) { this.priority = priority; }
}