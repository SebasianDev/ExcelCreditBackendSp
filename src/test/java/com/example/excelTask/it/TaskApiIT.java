package com.example.excelTask.it;
import com.example.excelTask.ExcelTaskApplication;
import com.example.excelTask.web.dto.TaskResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(
		  classes = ExcelTaskApplication.class,
		  webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
		  properties = "spring.profiles.active=test" // usa application-test.properties
		)
public class TaskApiIT {
	  @LocalServerPort int port;
	  @Autowired TestRestTemplate rest;

	  @Test
	  void createAndGet_flow_ok() {
	    String base = "http://localhost:" + port + "/api/v1/tasks";

	    var headers = new HttpHeaders();
	    headers.setContentType(MediaType.APPLICATION_JSON);
	    var req = new HttpEntity<>("{\"title\":\"IT task\"}", headers);

	    var created = rest.postForEntity(base, req, TaskResponse.class);
	    assertThat(created.getStatusCode()).isEqualTo(HttpStatus.CREATED);

	    Long id = created.getBody().id();
	    var got = rest.getForObject(base + "/" + id, TaskResponse.class);
	    assertThat(got.title()).isEqualTo("IT task");
	  }
}
