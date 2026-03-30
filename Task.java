import java.time.LocalDate;

class Task {
    String name;
    String category;
    boolean completed;
    String date;

    Task(String name, String category) {
        this.name = name;
        this.category = category;
        this.completed = false;
        this.date = LocalDate.now().toString();
    }

    Task(String name, String category, boolean completed, String date) {
        this.name = name;
        this.category = category;
        this.completed = completed;
        this.date = date;
    }

    public String toFileString() {
        return name + "," + category + "," + completed + "," + date;
    }

    public static Task fromFileString(String line) {
        String[] parts = line.split(",");

        // Safety check (prevents crash or wrong data)
        if (parts.length < 4) {
            return new Task(parts[0], "General", false, "Unknown");
        }

        return new Task(
            parts[0],
            parts[1],
            Boolean.parseBoolean(parts[2]),
            parts[3]
        );
    }
}