package com.feleayodeji.sms.service;

import com.feleayodeji.sms.dto.StudentDto;
import org.springframework.stereotype.Service;

import java.util.List;


public interface StudentService {
    List<StudentDto> getAllStudents();

    void createStudent(StudentDto student);

    StudentDto getStudentById(Long studentId);

    void updateStudent(StudentDto studentDto);

    void deleteStudent(Long studentId);
}
