package com.example.excelTask.web.dto;

import com.example.excelTask.domain.TaskStatus;
import java.time.Instant;
import java.time.LocalDate;

public record TaskResponse(
    Long id,
    String title,
    String description,
    LocalDate dueDate,
    TaskStatus status,
    Instant createdAt,
    Instant updatedAt
) {}