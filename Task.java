public class Task {
    String name, deadline, priority, category;
    boolean completed;

    public Task(String n, String d, String p, String c, boolean comp) {
        name = n;
        deadline = d;
        priority = p;
        category = c;
        completed = comp;
    }

    public String toFile() {
        return name + "," + deadline + "," + priority + "," + category + "," + completed;
    }

    public static Task fromFile(String line) {
        String[] p = line.split(",");
        return new Task(p[0], p[1], p[2], p[3], Boolean.parseBoolean(p[4]));
    }
}