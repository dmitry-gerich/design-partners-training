package com.workshop.tasktracker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TaskServiceTest {

    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService(new TaskDataStore());
    }

    // --- Existing tests (pass) ---

    @Test
    void findAll_returnsAllTasks() {
        List<Task> results = taskService.findAll();

        assertThat(results).hasSize(12);
    }

    @Test
    void findById_existingId_returnsTask() {
        Optional<Task> result = taskService.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getTitle()).isEqualTo("Set up CI pipeline");
    }

    @Test
    void findById_nonExistentId_returnsEmpty() {
        Optional<Task> result = taskService.findById(999L);

        assertThat(result).isEmpty();
    }

    @Test
    void findAll_tasksHaveAllStatuses() {
        List<Task> results = taskService.findAll();

        assertThat(results).extracting(Task::getStatus)
                .contains(TaskStatus.TODO, TaskStatus.IN_PROGRESS, TaskStatus.DONE, TaskStatus.BLOCKED);
    }

    @Test
    void findAll_tasksHaveTags() {
        List<Task> results = taskService.findAll();

        assertThat(results).allMatch(task -> !task.getTags().isEmpty());
    }

    @Test
    void findById_returnsCorrectFields() {
        Optional<Task> result = taskService.findById(3L);

        assertThat(result).isPresent();
        Task task = result.get();
        assertThat(task.getTitle()).isEqualTo("Fix login bug");
        assertThat(task.getStatus()).isEqualTo(TaskStatus.TODO);
        assertThat(task.getTags()).contains("backend", "auth", "bug");
    }

    // --- Task 1: Filter by status tests (FAIL — stub returns all tasks) ---

    @Test
    void filterByStatus_todo_returnsMatchingTasks() {
        List<Task> results = taskService.filterByStatus("TODO");

        assertThat(results).hasSize(5);
        assertThat(results).allMatch(task -> task.getStatus() == TaskStatus.TODO);
    }

    @Test
    void filterByStatus_caseInsensitive_returnsMatchingTasks() {
        List<Task> results = taskService.filterByStatus("in_progress");

        assertThat(results).hasSize(3);
        assertThat(results).allMatch(task -> task.getStatus() == TaskStatus.IN_PROGRESS);
    }

    @Test
    void filterByStatus_noMatch_throwsForInvalidStatus() {
        assertThatThrownBy(() -> taskService.filterByStatus("CANCELLED"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void filterByStatus_invalidStatus_throwsException() {
        assertThatThrownBy(() -> taskService.filterByStatus("INVALID"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // --- Task 2: Filter by tag tests (FAIL — stub returns all tasks) ---

    @Test
    void filterByTag_backend_returnsMatchingTasks() {
        List<Task> results = taskService.filterByTag("backend");

        assertThat(results).hasSize(5);
        assertThat(results).allMatch(task -> task.getTags().stream()
                .anyMatch(tag -> tag.equalsIgnoreCase("backend")));
    }

    @Test
    void filterByTag_caseInsensitive_returnsMatchingTasks() {
        List<Task> results = taskService.filterByTag("FRONTEND");

        assertThat(results).hasSize(4);
    }

    @Test
    void filterByTag_noMatch_returnsEmpty() {
        List<Task> results = taskService.filterByTag("nonexistent");

        assertThat(results).isEmpty();
    }

    @Test
    void filterByTag_partialMatch_returnsMatchingTasks() {
        List<Task> results = taskService.filterByTag("infra");

        assertThat(results).hasSize(4);
    }
}
