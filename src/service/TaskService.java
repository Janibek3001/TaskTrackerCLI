package service;

import model.Task;

import java.util.List;
import java.util.ArrayList;

public class TaskService {
    private final List<Task> taskList = new ArrayList<>();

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

}
