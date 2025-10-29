package com.example.excelTask.domain.exception;

public class TaskNotFoundException extends BusinessException {
    public TaskNotFoundException(Long id) {
        super("TASK_NOT_FOUND", "Task not found: " + id);
    }
}