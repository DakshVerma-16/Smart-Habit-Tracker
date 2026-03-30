import java.util.*;
import java.time.LocalDate;

class Analytics {

    public static void showStats(ArrayList<Task> tasks) {

        if (tasks.isEmpty()) {
            System.out.println("No tasks to analyze.");
            return;
        }

        int completed = 0;

        for (Task t : tasks) {
            if (t.completed) {
                completed++;
            }
        }

        int total = tasks.size();
        double percentage = (completed * 100.0) / total;

        System.out.println("\n===== Analytics =====");
        System.out.println("Total Tasks: " + total);
        System.out.println("Completed: " + completed);
        System.out.println("Pending: " + (total - completed));
        System.out.println("Productivity: " + String.format("%.2f", percentage) + "%");

        // 🔥 STREAK LOGIC
        int streak = calculateStreak(tasks);
        System.out.println("Current Streak: " + streak + " day(s)");

        // Motivation
        if (percentage == 100) {
            System.out.println("Perfect day, Excellent!");
        } else if (percentage >= 70) {
            System.out.println("Good job, Keep Going!");
        } else {
            System.out.println("You can do better, FOCUS!");
        }
    }

    // 🔥 STREAK FUNCTION
    public static int calculateStreak(ArrayList<Task> tasks) {

        HashSet<String> completedDays = new HashSet<>();

        for (Task t : tasks) {
            if (t.completed) {
                completedDays.add(t.date);
            }
        }

        int streak = 0;
        LocalDate today = LocalDate.now();

        while (true) {
            String date = today.minusDays(streak).toString();

            if (completedDays.contains(date)) {
                streak++;
            } else {
                break;
            }
        }

        return streak;
    }
}