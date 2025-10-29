package com.example.excelTask.web.mapper;
import com.example.excelTask.domain.Task;
import com.example.excelTask.web.dto.TaskRequest;
import com.example.excelTask.web.dto.TaskResponse;
import org.springframework.stereotype.Component;
@Component
public class TaskMapper {

    public Task toEntity(TaskRequest req) {
        Task t = new Task();
        t.setTitle(req.title());
        t.setDescription(req.description());
        t.setDueDate(req.dueDate());
        if (req.status() != null) t.setStatus(req.status());
        return t;
    }

    public void updateEntity(Task t, TaskRequest req) {
        t.setTitle(req.title());
        t.setDescription(req.description());
        t.setDueDate(req.dueDate());
        if (req.status() != null) t.setStatus(req.status());
    }

    public TaskResponse toResponse(Task t) {
        return new TaskResponse(
            t.getId(),
            t.getTitle(),
            t.getDescription(),
            t.getDueDate(),
            t.getStatus(),
            t.getCreatedAt(),
            t.getUpdatedAt()
        );
    }
}