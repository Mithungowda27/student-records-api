package com.studentrecords.student_records_api.controller;

import com.studentrecords.student_records_api.model.Student;
import com.studentrecords.student_records_api.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<ApiResponse<Student>> createStudent(@Valid @RequestBody Student student) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Student created successfully", studentService.createStudent(student)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudents() {
        return ResponseEntity.ok(ApiResponse.success("Students fetched successfully", studentService.getAllStudents()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Student>> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Student fetched successfully", studentService.getStudentById(id)));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<ApiResponse<Student>> getStudentByEmail(@PathVariable String email) {
        return ResponseEntity.ok(ApiResponse.success("Student fetched successfully", studentService.getStudentByEmail(email)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Student>> updateStudent(@PathVariable Long id, @Valid @RequestBody Student student) {
        return ResponseEntity.ok(ApiResponse.success("Student updated successfully", studentService.updateStudent(id, student)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok(ApiResponse.success("Student deleted successfully", null));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Student>>> searchStudents(@RequestParam String keyword) {
        return ResponseEntity.ok(ApiResponse.success("Search results fetched", studentService.searchStudents(keyword)));
    }

    @GetMapping("/course/{course}")
    public ResponseEntity<ApiResponse<List<Student>>> getByCourse(@PathVariable String course) {
        return ResponseEntity.ok(ApiResponse.success("Students fetched by course", studentService.getStudentsByCourse(course)));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<Student>>> getByStatus(@PathVariable Student.StudentStatus status) {
        return ResponseEntity.ok(ApiResponse.success("Students fetched by status", studentService.getStudentsByStatus(status)));
    }

    @GetMapping("/gpa")
    public ResponseEntity<ApiResponse<List<Student>>> getByMinGpa(@RequestParam Double minGpa) {
        return ResponseEntity.ok(ApiResponse.success("Students fetched by GPA", studentService.getStudentsByMinGpa(minGpa)));
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP", "service", "Student Records API"));
    }

    public record ApiResponse<T>(boolean success, String message, T data) {
        public static <T> ApiResponse<T> success(String message, T data) { return new ApiResponse<>(true, message, data); }
        public static <T> ApiResponse<T> error(String message) { return new ApiResponse<>(false, message, null); }
    }
}