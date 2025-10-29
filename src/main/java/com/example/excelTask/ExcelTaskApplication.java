package com.example.excelTask;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

import com.example.excelTask.domain.Task;
import com.example.excelTask.repository.TaskRepository;

@SpringBootApplication
public class ExcelTaskApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExcelTaskApplication.class, args);
	}
	 @Bean
	 @Profile("!test") 
	    CommandLineRunner init(TaskRepository repository) {
	        return args -> {
	        	Task task =new Task();
	        	task.setTitle("Primera Tarea");
	            repository.save(task);
	            System.out.println("Datos iniciales cargados.");
	        };
	    }
}

