package com.example.studentapi.Service;

import com.example.studentapi.DTO.StudentDTO;
import com.example.studentapi.Entity.Student;
import com.example.studentapi.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student saveStudent(StudentDTO studentDTO) {

        Student student = new Student();

        student.setName(studentDTO.getName());
        student.setEmail(studentDTO.getEmail());
        student.setAge(studentDTO.getAge());

        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, StudentDTO studentDTO) {

        Student student = studentRepository.findById(id).orElse(null);

        if (student != null) {

            student.setName(studentDTO.getName());
            student.setEmail(studentDTO.getEmail());
            student.setAge(studentDTO.getAge());

            return studentRepository.save(student);
        }

        return null;
    }

    public String deleteStudent(Long id) {

        studentRepository.deleteById(id);

        return "Student Deleted Successfully";
    }
}