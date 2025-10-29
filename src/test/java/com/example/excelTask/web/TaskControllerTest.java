package com.example.excelTask.web;
import com.example.excelTask.domain.TaskStatus;
import com.example.excelTask.service.TaskService;
import com.example.excelTask.web.dto.TaskRequest;
import com.example.excelTask.web.dto.TaskResponse;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(TaskController.class)
@ActiveProfiles("test")
public class TaskControllerTest {
	 @Autowired MockMvc mvc;
	  @MockBean TaskService service;

	  @Test
	  void create_returns201_andLocation() throws Exception {
	    var resp = new TaskResponse(1L, "T", null, null, TaskStatus.PENDING, Instant.now(), Instant.now());
	    Mockito.when(service.create(Mockito.any(TaskRequest.class))).thenReturn(resp);

	    mvc.perform(post("/api/v1/tasks")
	        .contentType(MediaType.APPLICATION_JSON)
	        .content("{\"title\":\"T\"}"))
	      .andExpect(status().isCreated())
	      .andExpect(header().string("Location", "/api/v1/tasks/1"));
	  }

	  @Test
	  void create_validationError_returns400() throws Exception {
	    mvc.perform(post("/api/v1/tasks")
	        .contentType(MediaType.APPLICATION_JSON)
	        .content("{\"title\":\"\"}"))
	      .andExpect(status().isBadRequest());
	  }
}
