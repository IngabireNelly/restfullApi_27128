package auca.ac.rw.question5_task_api.controller;

import auca.ac.rw.question5_task_api.model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    
    private List<Task> tasks = new ArrayList<>();
    private Long nextId = 1L;

    // Initialize with sample data
    public TaskController() {
        tasks.add(new Task(nextId++, "Complete Project", "Finish the Spring Boot project", "IN_PROGRESS", "HIGH", "2026-02-15"));
        tasks.add(new Task(nextId++, "Write Documentation", "Document API endpoints", "TODO", "MEDIUM", "2026-02-20"));
        tasks.add(new Task(nextId++, "Code Review", "Review teammate's code", "COMPLETED", "LOW", "2026-02-10"));
    }

    // GET all tasks
    @GetMapping
    public List<Task> getAllTasks() {
        return tasks;
    }

    // GET task by ID
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // POST - Create new task
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        task.setId(nextId++);
        tasks.add(task);
        return task;
    }

    // PUT - Update task
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task updatedTask) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId().equals(id)) {
                updatedTask.setId(id);
                tasks.set(i, updatedTask);
                return updatedTask;
            }
        }
        return null;
    }

    // DELETE task
    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {
        tasks.removeIf(task -> task.getId().equals(id));
        return "Task deleted successfully";
    }

    // GET tasks by status
    @GetMapping("/status/{status}")
    public List<Task> getTasksByStatus(@PathVariable String status) {
        return tasks.stream()
                .filter(task -> task.getStatus().equalsIgnoreCase(status))
                .toList();
    }

    // GET tasks by priority
    @GetMapping("/priority/{priority}")
    public List<Task> getTasksByPriority(@PathVariable String priority) {
        return tasks.stream()
                .filter(task -> task.getPriority().equalsIgnoreCase(priority))
                .toList();
    }
}