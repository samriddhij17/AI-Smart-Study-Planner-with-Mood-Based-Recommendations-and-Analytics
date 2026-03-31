import java.util.*;

public class Analytics {

    @SuppressWarnings("SizeReplaceableByIsEmpty")
    public static void showStats(List<Task> tasks) {

        int done = 0;

        for (Task t : tasks) {
            if (t.completed) done++;
        }

        @SuppressWarnings("SizeReplaceableByIsEmpty")
        double score = (tasks.size() == 0) ? 0 : (done * 100.0 / tasks.size());

        System.out.println("\n========== ANALYTICS ==========");
        System.out.println("Total Tasks: " + tasks.size());
        System.out.println("Completed Tasks: " + done);
        System.out.println("Pending Tasks: " + (tasks.size() - done));
        System.out.println("Productivity Score: " + String.format("%.2f", score) + "%");

        if (score < 40) {
            System.out.println("Productivity Level: LOW");
        } else if (score < 70) {
            System.out.println("Productivity Level: MEDIUM");
        } else {
            System.out.println("Productivity Level: HIGH");
        }

        if (tasks.size() == 0) {
            System.out.println("No tasks added yet. Start planning!");
        } else if (done == tasks.size()) {
            System.out.println("Excellent! All tasks completed 🎉");
        } else if (done == 0) {
            System.out.println("You haven’t completed any tasks yet. Start small!");
        }

        System.out.println("================================\n");
    }
}