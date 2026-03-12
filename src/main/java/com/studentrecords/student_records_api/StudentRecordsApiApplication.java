package com.studentrecords.student_records_api;

import com.studentrecords.student_records_api.model.Student;
import com.studentrecords.student_records_api.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;

@SpringBootApplication
@RequiredArgsConstructor
public class StudentRecordsApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentRecordsApiApplication.class, args);
	}

	@Bean
	CommandLineRunner seedData(StudentRepository repository) {
		return args -> {
			repository.save(Student.builder().firstName("Aarav").lastName("Sharma")
					.email("aarav.sharma@university.edu").dateOfBirth(LocalDate.of(2002, 5, 14))
					.course("Computer Science").year(3).gpa(8.7).phone("+91-9876543210").build());

			repository.save(Student.builder().firstName("Priya").lastName("Patel")
					.email("priya.patel@university.edu").dateOfBirth(LocalDate.of(2001, 8, 22))
					.course("Electronics Engineering").year(4).gpa(9.1).phone("+91-9876543211").build());

			repository.save(Student.builder().firstName("Rohan").lastName("Kumar")
					.email("rohan.kumar@university.edu").dateOfBirth(LocalDate.of(2003, 1, 10))
					.course("Computer Science").year(2).gpa(7.5).phone("+91-9876543212").build());
		};
	}
}