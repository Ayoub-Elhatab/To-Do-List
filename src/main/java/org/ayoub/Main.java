package org.ayoub;


import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final TaskManager taskManager = new TaskManager();

    public static void main(String[] args) {

        System.out.println("To Do List App");

        while (true) {
            System.out.println("--------------------------");
            System.out.println("1. Add Task");
            System.out.println("2. Update Task");
            System.out.println("3. List Tasks");
            System.out.println("4. Mark task as complete");
            System.out.println("5. Delete Task");
            System.out.println("6. Exit");
            System.out.println("--------------------------");
            System.out.println();
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    updateTask();
                    break;
                case 3:
                    taskManager.viewTasks();
                    break;
                case 4:
                    markTaskComplete();
                    break;
                case 5:
                    deleteTask();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

    private static void addTask() {
        System.out.print("Enter Task description: ");
        String description = scanner.nextLine().trim();

        if (description.isEmpty()) {
            System.out.println("Task description cannot be empty!");
            return;
        }

        Task task = new Task(taskManager.getNextId(), description, false);
        taskManager.addTask(task);
    }

    private static void updateTask(){
        System.out.print("Enter Task ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter new description: ");
        String newDescription = scanner.nextLine().trim();
        taskManager.updateTask(id, newDescription);

    }


    private static void markTaskComplete() {
        System.out.print("Enter Task ID to mark complete: ");
        int id = scanner.nextInt();
        taskManager.markTaskComplete(id);
    }

    private static void deleteTask() {
        System.out.print("Enter Task ID to delete: ");
        int id = scanner.nextInt();
        taskManager.deleteTask(id);
    }
}
