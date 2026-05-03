package com.example.studentApp.Service.Impl;

import com.example.studentApp.DTO.StudentDto;
import com.example.studentApp.Entity.Student;
import com.example.studentApp.Mapper.StudentMapper;
import com.example.studentApp.Repository.StudentRepo;
import com.example.studentApp.Service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentImpl implements StudentService {
    private StudentRepo studentRepo;

    public StudentImpl(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepo.findAll();
        List<StudentDto> studentDtos = students.stream()
                .map(student -> StudentMapper.mapToStudentDto(student))
                .collect(Collectors.toList());

        return studentDtos;
    }

    public void createStudent(StudentDto studentDto) {
        Student student = StudentMapper.mapToStudent(studentDto);
        studentRepo.save(student);

    }

    @Override
    public StudentDto getStuddentById(Long studentId) {
        Student student = studentRepo.findById(studentId).get();
        StudentDto studentDto = StudentMapper.mapToStudentDto(student);
        return studentDto;
    }

    @Override
    public void updateStudent(StudentDto studentDto) {
        studentRepo.save(StudentMapper.mapToStudent(studentDto));
    }

    @Override
    public void deleteStudent(Long studentId) {
        studentRepo.deleteById(studentId);

    }
}
