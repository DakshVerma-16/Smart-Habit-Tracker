import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static TaskManager manager = new TaskManager(FileManager.loadTasks());

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n==== Smart Habit Tracker ====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task Complete");
            System.out.println("4. View Analytics");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    manager.viewTasks();
                    break;
                case 3:
                    markComplete();
                    break;
                case 4:
                    Analytics.showStats(manager.getTasks());
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addTask() {
        System.out.print("Enter task name: ");
        String name = sc.nextLine();

        System.out.print("Enter category: ");
        String category = sc.nextLine();

        manager.addTask(name, category);
    }

    static void markComplete() {
        manager.viewTasks();
        System.out.print("Enter task number: ");
        int index = sc.nextInt() - 1;

        manager.markComplete(index);
    }
}