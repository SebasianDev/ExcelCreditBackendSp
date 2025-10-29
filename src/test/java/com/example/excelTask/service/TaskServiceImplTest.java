package com.example.excelTask.service;
import com.example.excelTask.domain.Task;
import com.example.excelTask.domain.TaskStatus;
import com.example.excelTask.domain.exception.TaskNotFoundException;
import com.example.excelTask.repository.TaskRepository;
import com.example.excelTask.web.dto.TaskRequest;
import com.example.excelTask.web.dto.TaskResponse;
import com.example.excelTask.web.mapper.TaskMapper;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class TaskServiceImplTest {
	TaskRepository repo = mock(TaskRepository.class);
	  TaskMapper mapper = new TaskMapper();
	  TaskService service = new TaskServiceImpl(repo, mapper);
	  @Test
	  void create_persistsAndReturnsDto() {
	    when(repo.save(any(Task.class))).thenAnswer(inv -> {
	      Task t = inv.getArgument(0); t.setId(10L); return t;
	    });

	    TaskResponse r = service.create(new TaskRequest("Title", "Desc", null, null));

	    verify(repo).save(any(Task.class));
	    assertThat(r.id()).isEqualTo(10L);
	    assertThat(r.title()).isEqualTo("Title");
	  }
	  @Test
	  void getById_notFound_throws() {
	    when(repo.findById(99L)).thenReturn(Optional.empty());
	    assertThatThrownBy(() -> service.getById(99L))
	      .isInstanceOf(TaskNotFoundException.class)
	      .hasMessageContaining("Task not found");
	  }

	  @Test
	  void list_withStatus_callsCustomQuery() {
	    Task t = new Task(); t.setTitle("A"); t.setStatus(TaskStatus.DONE);
	    when(repo.findByStatus(TaskStatus.DONE)).thenReturn(List.of(t));

	    var out = service.list(TaskStatus.DONE);

	    assertThat(out).hasSize(1);
	    assertThat(out.get(0).status()).isEqualTo(TaskStatus.DONE);
	  }
}
