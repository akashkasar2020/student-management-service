package com.studentmanagement.service;

import com.studentmanagement.dto.StudentRequest;
import com.studentmanagement.dto.StudentResponse;
import com.studentmanagement.model.Student;
import com.studentmanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public StudentResponse addStudent(StudentRequest request) {
        Student student = new Student();
        student.setStudentName(request.getStudentName());
        student.setStudentId(request.getStudentId());
        student.setGrade(request.getGrade());
        student.setMobileNumber(request.getMobileNumber());
        student.setSchoolName(request.getSchoolName());

        Student saved = studentRepository.save(student);
        return StudentResponse.from(saved);
    }

    public StudentResponse getStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
        return StudentResponse.from(student);
    }

    public StudentResponse getStudentByStudentId(String studentId) {
        Student student = studentRepository.findByStudentId(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + studentId));
        return StudentResponse.from(student);
    }

    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(StudentResponse::from)
                .collect(Collectors.toList());
    }

    public StudentResponse updateStudent(Long id, StudentRequest request) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));

        student.setStudentName(request.getStudentName());
        student.setGrade(request.getGrade());
        student.setMobileNumber(request.getMobileNumber());
        student.setSchoolName(request.getSchoolName());
        student.setUpdatedAt(System.currentTimeMillis());

        Student updated = studentRepository.save(student);
        return StudentResponse.from(updated);
    }

    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
        studentRepository.delete(student);
    }
}