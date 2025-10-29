package com.example.excelTask.domain.exception;

public class TaskAlreadyDoneException extends BusinessException {
    public TaskAlreadyDoneException(Long id) {
        super("TASK_ALREADY_DONE", "Task " + id + " is already DONE and cannot be modified.");
    }
}