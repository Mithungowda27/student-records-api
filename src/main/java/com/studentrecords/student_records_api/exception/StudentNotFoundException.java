package com.studentrecords.student_records_api.exception;

public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(String message) { super(message); }
}