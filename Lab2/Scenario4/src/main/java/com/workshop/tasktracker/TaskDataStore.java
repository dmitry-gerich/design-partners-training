package com.workshop.tasktracker;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TaskDataStore {

    private final List<Task> tasks = List.of(
            new Task(1L, "Set up CI pipeline", "Configure GitHub Actions for the project",
                    TaskStatus.DONE, List.of("devops", "infrastructure")),
            new Task(2L, "Design landing page", "Create mockups for the new landing page",
                    TaskStatus.IN_PROGRESS, List.of("frontend", "design")),
            new Task(3L, "Fix login bug", "Users can't log in with SSO",
                    TaskStatus.TODO, List.of("backend", "auth", "bug")),
            new Task(4L, "Write API docs", "Document REST endpoints with OpenAPI",
                    TaskStatus.TODO, List.of("backend", "documentation")),
            new Task(5L, "Add dark mode", "Implement dark mode toggle in settings",
                    TaskStatus.BLOCKED, List.of("frontend", "design")),
            new Task(6L, "Database migration", "Migrate from MySQL to PostgreSQL",
                    TaskStatus.IN_PROGRESS, List.of("backend", "infrastructure", "database")),
            new Task(7L, "Code review guidelines", "Write team code review standards",
                    TaskStatus.DONE, List.of("documentation", "process")),
            new Task(8L, "Performance audit", "Profile and optimize slow endpoints",
                    TaskStatus.TODO, List.of("backend", "performance")),
            new Task(9L, "Update dependencies", "Bump Spring Boot and other deps",
                    TaskStatus.TODO, List.of("backend", "infrastructure")),
            new Task(10L, "User onboarding flow", "Build new user welcome wizard",
                    TaskStatus.BLOCKED, List.of("frontend", "ux")),
            new Task(11L, "API rate limiting", "Add rate limiting to public endpoints",
                    TaskStatus.IN_PROGRESS, List.of("backend", "infrastructure", "security")),
            new Task(12L, "Accessibility review", "Audit UI for WCAG compliance",
                    TaskStatus.TODO, List.of("frontend", "ux", "documentation"))
    );

    public List<Task> getAllTasks() {
        return tasks;
    }
}
