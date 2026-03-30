import java.util.*;

class TaskManager {

    private ArrayList<Task> tasks;

    TaskManager(ArrayList<Task> tasks) {
        this.tasks = tasks;
    }

    public void addTask(String name, String category) {
        tasks.add(new Task(name, category));
        FileManager.saveTasks(tasks);
        System.out.println("Task added!");
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        System.out.println("\nYour Tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            Task t = tasks.get(i);
            String status = t.completed ? "[Done]" : "[X]";

            System.out.println(
                (i + 1) + ". " + t.name +
                " | " + t.category +
                " | " + t.date +
                " | " + status
            );
        }
    }

    public void markComplete(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).completed = true;
            FileManager.saveTasks(tasks);
            System.out.println("Marked complete!");
        } else {
            System.out.println("Invalid number!");
        }
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }
}