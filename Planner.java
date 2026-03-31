import java.io.PrintWriter;
import java.util.*;

public class Planner {

    List<Task> tasks = new ArrayList<>();

    public void load() {
        tasks = FileManager.load();
    }

    public void save() {
        FileManager.save(tasks);
    }

    public void add(String n, String d, String p, String c) {
        tasks.add(new Task(n, d, p, c, false));
        System.out.println("Task added!");
        DBManager.insert(tasks.get(tasks.size() - 1));
    }

    public void view() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks.");
            return;
        }

        int i = 1;
        for (Task t : tasks) {
            System.out.println(i++ + ". " + t.name + " | " + t.priority + " | Done: " + t.completed);
        }
    }

    public void complete(int i) {
        if (i >= 0 && i < tasks.size()) {
            tasks.get(i).completed = true;
            System.out.println("Completed!");
        } else {
            System.out.println("Invalid index.");
        }
    }

    public String getTaskNames() {
        StringBuilder s = new StringBuilder();
        for (Task t : tasks) s.append(t.name).append(", ");
        return s.toString();
    }

    public void delete(int i) {
    if (i >= 0 && i < tasks.size()) {
        tasks.remove(i);
        System.out.println("Task deleted!");
    } else 
        {
        System.out.println("Invalid index");
        }
    }
    public void search(String keyword) 
    {
        for (Task t : tasks) 
        {
        if (t.name.toLowerCase().contains(keyword.toLowerCase())) {
            System.out.println(t.name + " | " + t.priority);
        }
        }
    }

    public void sortByPriority() 
    {
    tasks.sort((a, b) -> a.priority.compareTo(b.priority));
    System.out.println("Sorted by priority!");
    }

    @SuppressWarnings("UseSpecificCatch")
    public void exportReport() {
    try {
        try (PrintWriter w = new PrintWriter("data/report.txt")) {
            for (Task t : tasks) {
                w.println(t.name + " | Done: " + t.completed);
            }
        }
        System.out.println("Report exported!");
    } catch (Exception e) {
        System.out.println("Error exporting");
    }
}


}