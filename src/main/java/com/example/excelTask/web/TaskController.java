package com.example.excelTask.web;
import com.example.excelTask.domain.TaskStatus;
import com.example.excelTask.service.TaskService;
import com.example.excelTask.web.dto.TaskRequest;
import com.example.excelTask.web.dto.TaskResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {
	 private final TaskService service;
	    public TaskController(TaskService service) { this.service = service; }
	    
	    @PostMapping
	    public ResponseEntity<TaskResponse> create(@Valid @RequestBody TaskRequest request) {
	        TaskResponse created = service.create(request);
	        return ResponseEntity
	                .created(URI.create("/api/v1/tasks/" + created.id()))
	                .body(created);
	    }

	    @GetMapping("/{id}")
	    public TaskResponse getById(@PathVariable Long id) {
	        return service.getById(id);
	    }

	    @GetMapping
	    public List<TaskResponse> list(@RequestParam(value = "status", required = false) TaskStatus status) {
	        return service.list(status);
	    }

	    @PutMapping("/{id}")
	    public TaskResponse update(@PathVariable Long id, @Valid @RequestBody TaskRequest request) {
	        return service.update(id, request);
	    }

	    @DeleteMapping("/{id}")
	    @ResponseStatus(HttpStatus.NO_CONTENT)
	    public void delete(@PathVariable Long id) {
	        service.delete(id);
	    }
}
