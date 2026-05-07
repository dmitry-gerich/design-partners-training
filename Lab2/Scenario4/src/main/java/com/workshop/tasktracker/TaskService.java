package com.workshop.tasktracker;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskDataStore dataStore;

    public TaskService(TaskDataStore dataStore) {
        this.dataStore = dataStore;
    }

    public List<Task> findAll() {
        return dataStore.getAllTasks();
    }

    public Optional<Task> findById(Long id) {
        return dataStore.getAllTasks().stream()
                .filter(task -> task.getId().equals(id))
                .findFirst();
    }

    public List<Task> filterByStatus(String status) {
        // TODO: implement status filtering
        return findAll();
    }

    public List<Task> filterByTag(String tag) {
        // TODO: implement tag filtering
        return findAll();
    }
}
