package service;

import model.Task;

import java.util.List;
import java.util.ArrayList;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class TaskService {
    private final List<Task> taskList = new ArrayList<>();
    private final Path PATH_FILE = Paths.get("tasks.json");

    public void addTask(String description) {
        int id;
        if (taskList.isEmpty()) {
            id = 1;
        } else {
            id = taskList.get(taskList.size() - 1).getId() + 1;
        }

        taskList.add(new Task(id, description));
    }

    public void listTask() {
         if (taskList.isEmpty()) {
            System.out.println("List is empty");
            return;
        }

        for (Task task : taskList) {
            System.out.println(task);
        }
    }

    public void saveTasks() {
        StringBuilder json = new StringBuilder("[\n");

        for (int i = 0; i < taskList.size(); i++) {
            Task t = taskList.get(i);

            json.append(t.toJson());

            if (i <  taskList.size() - 1) {
                json.append(",\n");
            }
        }
        json.append("\n]");

        try {
            Files.writeString(PATH_FILE, json.toString());
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

}
