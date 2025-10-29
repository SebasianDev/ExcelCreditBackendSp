package com.example.excelTask.web.dto;

import com.example.excelTask.domain.TaskStatus;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record TaskRequest(
    @NotBlank String title,
    @Size(max = 2000) String description,
    LocalDate dueDate,
    TaskStatus status 
) {}
