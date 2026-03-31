import java.util.*;


public class Main {
        

    public static void main(String[] args) {
        DBManager.connect();

        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        Planner p = new Planner();
        p.load();

        while (true) {

            System.out.println("\n==============================");
            System.out.println("   AI SMART STUDY PLANNER");
            System.out.println("==============================");

            System.out.println("1 Add Task");
            System.out.println("2 View Tasks");
            System.out.println("3 Complete Task");
            System.out.println("4 Analytics");
            System.out.println("5 AI Suggest");
            System.out.println("6 AI Breakdown");
            System.out.println("7 AI Plan");
            System.out.println("8 AI Motivation");
            System.out.println("9 Delete Task");
            System.out.println("10 Edit Task");
            System.out.println("11 Search Task");
            System.out.println("12 Sort Tasks");
            System.out.println("13 AI What To Do Now");
            System.out.println("14 Export Report");
            System.out.println("15 Exit");

            int ch;
            try {
                ch = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input");
                continue;
            }

            switch (ch) {

                case 1 -> {
                    System.out.print("Name: ");
                    String n = sc.nextLine();
                    System.out.print("Deadline: ");
                    String d = sc.nextLine();
                    System.out.print("Priority: ");
                    String pr = sc.nextLine();
                    System.out.print("Category: ");
                    String c = sc.nextLine();
                    p.add(n, d, pr, c);
                }

                case 2 -> p.view();

                case 3 -> {
                    System.out.print("Index: ");
                    int idx = Integer.parseInt(sc.nextLine());
                    p.complete(idx - 1);
                }

                case 4 -> Analytics.showStats(p.tasks);

                case 5 -> {
                    System.out.print("Mood: ");
                    AIService.suggest(sc.nextLine());
                }

                case 6 -> {
                    System.out.print("Task: ");
                    AIService.breakdown(sc.nextLine());
                }

                case 7 -> {
                    System.out.print("Mood: ");
                    String mood = sc.nextLine();
                    AIService.plan(mood, p.getTaskNames());
                }

                case 8 -> {
                    System.out.print("Mood: ");
                    AIService.motivate(sc.nextLine());
                }

                case 9 -> 
                {
                    System.out.print("Index: ");
                    p.delete(Integer.parseInt(sc.nextLine()) - 1);
                }

                case 10 -> 
                {
                    System.out.println("Edit not implemented yet (optional)");
                }

                case 11 -> 
                {
                    System.out.print("Keyword: ");
                    p.search(sc.nextLine());
                }

                case 12 -> p.sortByPriority();

                case 13 -> AIService.whatNow(p.getTaskNames());

                case 14 -> p.exportReport();

                case 15 -> {
                    p.save();
                    return;
                }
            }
        }
    }
}