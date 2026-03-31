import java.io.*;
import java.util.*;

public class FileManager {

    public static void save(List<Task> tasks) {
        try {
            File dir = new File("data");
            if (!dir.exists()) dir.mkdir();

            try (PrintWriter w = new PrintWriter(new FileWriter("data/tasks.txt"))) {
                for (Task t : tasks) {
                    w.println(t.toFile());
                }
            }

        } catch (IOException e) {
            System.out.println("Save error: " + e.getMessage());
        }
    }

    public static List<Task> load() {
        List<Task> list = new ArrayList<>();

        try {
            File file = new File("data/tasks.txt");
            if (!file.exists()) return list;

            try (BufferedReader r = new BufferedReader(new FileReader(file))) {
                String line;
                
                while ((line = r.readLine()) != null) 
                {
                    list.add(Task.fromFile(line));
                }
            }

        } catch (IOException e) {
            System.out.println("Load error: " + e.getMessage());
        }

        return list;
    }
}