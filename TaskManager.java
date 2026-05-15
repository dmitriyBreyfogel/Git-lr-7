import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class TaskManager {
    private static final class Task {
        private final int id;
        private final String title;
        private boolean completed;

        private Task(int id, String title) {
            this.id = id;
            this.title = title;
            this.completed = false;
        }
    }

    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Personal task manager"); // commit 1
        System.out.println("===================");

        while (true) {
            System.out.println();
            System.out.println("Available commands:"); // commit 7
            System.out.println("  list   - show all tasks");
            System.out.println("  add    - add a new task by title"); // commit 8
            System.out.println("  done   - mark a task as done");
            System.out.println("  delete - delete a task");
            System.out.println("  clear  - clear completed tasks");
            System.out.println("  exit   - exit the program");
            System.out.print("Enter command: ");

            String command = scanner.nextLine().trim().toLowerCase(Locale.ROOT);

            if (matches(command, "list", "l", "checklist")) { // commit 2
                manager.listTasks();
            } else if (matches(command, "add", "a", "append", "insert")) { // commit 3, 6
                manager.addTask(scanner);
            } else if (matches(command, "done", "d")) {
                manager.markTaskDone(scanner);
            } else if (matches(command, "delete", "del", "remove", "r")) { // commit 5, 9
                manager.deleteTask(scanner);
            } else if (matches(command, "clear", "c")) {
                manager.clearCompleted();
            } else if (matches(command, "exit", "quit", "e", "q", "leave")) { // commit 4
                System.out.println("Task manager is closing."); // commit 4
                return;
            } else {
                System.out.println("Error: unknown command."); // commit 4
            }
        }
    }

    private void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Task list is empty.");
            return;
        }

        System.out.println();
        System.out.println("Current task list:"); // commit 10
        for (Task task : tasks) {
            String status = task.completed ? "[x]" : "[ ]";
            System.out.printf("  %s %d. %s%n", status, task.id, task.title);
        }
    }

    private void addTask(Scanner scanner) {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Task title cannot be empty.");
            return;
        }

        Task task = new Task(nextId, title);
        tasks.add(task);
        nextId++;

        System.out.printf("Task %d added.%n", task.id);
    }

    private void markTaskDone(Scanner scanner) {
        if (tasks.isEmpty()) {
            System.out.println("Task list is empty.");
            return;
        }

        System.out.print("Enter task id: ");
        Integer id = readId(scanner);
        if (id == null) {
            return;
        }

        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("Task with this id was not found.");
            return;
        }

        if (task.completed) {
            System.out.println("Task is already completed.");
            return;
        }

        task.completed = true;
        System.out.printf("Task '%s' marked as done.%n", task.title);
    }

    private void deleteTask(Scanner scanner) {
        if (tasks.isEmpty()) {
            System.out.println("Task list is empty.");
            return;
        }

        System.out.print("Enter task id to delete: ");
        Integer id = readId(scanner);
        if (id == null) {
            return;
        }

        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("Task with this id was not found.");
            return;
        }

        tasks.remove(task);
        System.out.printf("Task '%s' deleted.%n", task.title);
    }

    private void clearCompleted() {
        if (tasks.isEmpty()) {
            System.out.println("Task list is empty.");
            return;
        }

        int initialSize = tasks.size();
        tasks.removeIf(task -> task.completed);
        int removedCount = initialSize - tasks.size();

        if (removedCount == 0) {
            System.out.println("There are no completed tasks.");
            return;
        }

        System.out.printf("%d completed task(s) cleared.%n", removedCount);
    }

    private Task findTaskById(int id) {
        for (Task task : tasks) {
            if (task.id == id) {
                return task;
            }
        }
        return null;
    }

    private static Integer readId(Scanner scanner) {
        String value = scanner.nextLine().trim();
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            System.out.println("Invalid id.");
            return null;
        }
    }

    private static boolean matches(String command, String... names) {
        for (String name : names) {
            if (command.equals(name)) {
                return true;
            }
        }
        return false;
    }
}
