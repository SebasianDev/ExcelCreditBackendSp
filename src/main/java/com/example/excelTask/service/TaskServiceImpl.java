package com.example.excelTask.service;
import com.example.excelTask.domain.Task;
import com.example.excelTask.domain.TaskStatus;
import com.example.excelTask.domain.exception.TaskAlreadyDoneException;
import com.example.excelTask.domain.exception.TaskNotFoundException;
import com.example.excelTask.repository.TaskRepository;
import com.example.excelTask.web.dto.TaskRequest;
import com.example.excelTask.web.dto.TaskResponse;
import com.example.excelTask.web.mapper.TaskMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
@Transactional
public class TaskServiceImpl implements TaskService {
	  private final TaskRepository repo;
	    private final TaskMapper mapper;

	    public TaskServiceImpl(TaskRepository repo, TaskMapper mapper) {
	        this.repo = repo;
	        this.mapper = mapper;
	    }

	    @Override
	    public TaskResponse create(TaskRequest request) {
	        Task entity = mapper.toEntity(request);
	        Task saved = repo.save(entity);
	        return mapper.toResponse(saved);
	    }

	    @Override
	    @Transactional(readOnly = true)
	    public TaskResponse getById(Long id) {
	        Task t = repo.findById(id)
	            .orElseThrow(() -> new TaskNotFoundException(id));
	        return mapper.toResponse(t);
	    }

	    @Override
	    @Transactional(readOnly = true)
	    public List<TaskResponse> list(TaskStatus status) {
	        List<Task> tasks = (status == null) ? repo.findAll() : repo.findByStatus(status);
	        return tasks.stream().map(mapper::toResponse).toList();
	    }

	    @Override
	    public TaskResponse update(Long id, TaskRequest request) {
	        Task t = repo.findById(id)
	            .orElseThrow(() -> new TaskNotFoundException(id));
     mapper.updateEntity(t, request);
	        return mapper.toResponse(t);
	    }

	    @Override
	    public TaskResponse complete(Long id) {
	    	  Task t = repo.findById(id)
	  	            .orElseThrow(() -> new TaskNotFoundException( id));
	  	   
	  	      if(t.getStatus()==TaskStatus.DONE) {
	  	    	  throw new TaskAlreadyDoneException(id);
	  	      }
	  	    t.setStatus(TaskStatus.DONE);
	  	      repo.save(t);
	  	        return mapper.toResponse(t);
	    }
	    
	    
	    @Override
	    public void delete(Long id) {
	        if (!repo.existsById(id)) throw new IllegalArgumentException("Task not found: " + id);
	        repo.deleteById(id);
	    }
}
