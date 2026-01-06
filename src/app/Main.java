package app;

import service.TaskService;

public class Main {
    private static final TaskService service = new TaskService();

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Please, provide command");
            return;
        }

        String command = args[0];

        switch (command){
            case "add" -> {
                if (args.length < 2) {
                    System.out.println("Error: Description is required");
                    return;
                }
                service.addTask(args[1]);
                service.saveTasks();
                System.out.println("Task added successfully! (ID: 1)");
            }
            case "list" -> {
                System.out.println("List of tasks:");
                service.listTask();
            }
            default -> {
                System.out.println("Unknown command");
            }
        }
    }
}
