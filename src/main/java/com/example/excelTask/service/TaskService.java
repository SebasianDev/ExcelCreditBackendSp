package com.example.excelTask.service;
import java.util.List;

import com.example.excelTask.domain.TaskStatus;
import com.example.excelTask.web.dto.TaskRequest;
import com.example.excelTask.web.dto.TaskResponse;
public interface TaskService {
    TaskResponse create(TaskRequest request);
    TaskResponse getById(Long id);
    List<TaskResponse> list(TaskStatus status);
    TaskResponse update(Long id, TaskRequest request);
    TaskResponse complete(Long id);
    void delete(Long id);
}
