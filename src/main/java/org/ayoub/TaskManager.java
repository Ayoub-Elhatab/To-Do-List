package org.ayoub;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TaskManager {

    private List<Task> tasks = new ArrayList<>();
    private final String filePath = "tasks.json";

    public TaskManager() {
        loadTasksFromFile();
    }

    // add new task
    public void addTask(Task task){
        tasks.add(task);
        System.out.println("The Task is added");
        System.out.println();
        saveTaskstoFile();
    }

    // update existing task
    public void updateTask(int id, String description){
        boolean found = false;
        for(Task task : tasks){
            if(task.getId() == id){
                task.setDescription(description);
                System.out.println("Task is updated!");
                System.out.println();
                found = true;

                saveTaskstoFile();
                break;
            }
        }
        if(!found){
            System.out.println("Task with ID " + id + " not found.");
            System.out.println();
        }

    }

    // list of tasks
    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
        } else {
            System.out.println("List of Tasks: ");
            tasks.forEach(System.out::println);
        }
        System.out.println();
    }


    // mark task as compeleted
    public void markTaskComplete(int id) {
        boolean found = false;
        for (Task task : tasks) {
            if (task.getId() == id) {
                if (task.isCompleted()) {
                    System.out.println("Task is already marked as complete.");
                } else {
                    task.setCompleted(true);
                    System.out.println("Task with ID " + id + " marked as complete!");
                    saveTaskstoFile();
                }
                System.out.println();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Task with ID " + id + " not found.");
            System.out.println();
        }
    }


    // delete task
    public void deleteTask(int id) {
        boolean removed = tasks.removeIf(task -> task.getId() == id);
        if (removed) {
            System.out.println("Task deleted successfully.");
            System.out.println();
            saveTaskstoFile();
        } else {
            System.out.println("Task not found.");
            System.out.println();
        }
    }

    public int getNextId() {
        int maxId = 0;
        for (Task task : tasks) {
            if (task.getId() > maxId) {
                maxId = task.getId();
            }
        }
        return maxId + 1;
    }

    // save task to a file
    public void saveTaskstoFile(){
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (FileWriter writer = new FileWriter(filePath)){
            String toJson = gson.toJson(tasks);
            writer.write(toJson);
        } catch(FileNotFoundException e){
            System.out.println("could not find the file");
        }catch (IOException e) {
            System.out.println("error saving task");
        }

    }

    public void loadTasksFromFile() {
        Gson gson = new Gson();
        try (FileReader reader = new FileReader(filePath)) {
            Type taskListType = new TypeToken<ArrayList<Task>>() {}.getType();
            List<Task> loadedTasks = gson.fromJson(reader, taskListType);

            tasks = Objects.requireNonNullElseGet(loadedTasks, ArrayList::new);
        } catch (FileNotFoundException e) {
            tasks = new ArrayList<>();
            System.out.println("No saved tasks found. Starting fresh.");
        } catch (IOException e) {
            System.out.println("error reading tasks");
        }
    }








}

