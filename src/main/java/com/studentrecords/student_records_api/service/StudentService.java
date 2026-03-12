package com.studentrecords.student_records_api.service;

import com.studentrecords.student_records_api.exception.DuplicateEmailException;
import com.studentrecords.student_records_api.exception.StudentNotFoundException;
import com.studentrecords.student_records_api.model.Student;
import com.studentrecords.student_records_api.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    public Student createStudent(Student student) {
        if (studentRepository.existsByEmail(student.getEmail()))
            throw new DuplicateEmailException("Student with email '" + student.getEmail() + "' already exists");
        return studentRepository.save(student);
    }

    @Transactional(readOnly = true)
    public List<Student> getAllStudents() { return studentRepository.findAll(); }

    @Transactional(readOnly = true)
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with ID: " + id));
    }

    @Transactional(readOnly = true)
    public Student getStudentByEmail(String email) {
        return studentRepository.findByEmail(email)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with email: " + email));
    }

    public Student updateStudent(Long id, Student updatedStudent) {
        Student existing = getStudentById(id);
        if (!existing.getEmail().equals(updatedStudent.getEmail()) &&
                studentRepository.existsByEmail(updatedStudent.getEmail()))
            throw new DuplicateEmailException("Email '" + updatedStudent.getEmail() + "' is already in use");

        existing.setFirstName(updatedStudent.getFirstName());
        existing.setLastName(updatedStudent.getLastName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setDateOfBirth(updatedStudent.getDateOfBirth());
        existing.setCourse(updatedStudent.getCourse());
        existing.setYear(updatedStudent.getYear());
        existing.setGpa(updatedStudent.getGpa());
        existing.setPhone(updatedStudent.getPhone());
        existing.setStatus(updatedStudent.getStatus());
        return studentRepository.save(existing);
    }

    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        studentRepository.delete(student);
    }

    @Transactional(readOnly = true)
    public List<Student> searchStudents(String keyword) { return studentRepository.searchStudents(keyword); }

    @Transactional(readOnly = true)
    public List<Student> getStudentsByCourse(String course) { return studentRepository.findByCourse(course); }

    @Transactional(readOnly = true)
    public List<Student> getStudentsByStatus(Student.StudentStatus status) { return studentRepository.findByStatus(status); }

    @Transactional(readOnly = true)
    public List<Student> getStudentsByMinGpa(Double minGpa) { return studentRepository.findByGpaGreaterThanEqual(minGpa); }
}