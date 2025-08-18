package com.managementsystem.system.management.service;

import com.managementsystem.system.management.entity.RollNumber;
import com.managementsystem.system.management.entity.Student;
import com.managementsystem.system.management.repository.RollNumberRepository;
import com.managementsystem.system.management.repository.StudentRepository;
import com.managementsystem.system.management.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private RollNumberRepository rollRepo;

    @Autowired
    private SubjectRepository subjectRepo;

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public Student getStudent(Long id) {
        return studentRepo.findById(id).orElseThrow();
    }

    public Student saveStudent(Student student) {
        return studentRepo.save(student);
    }

    public void deleteStudent(Long id) {
        studentRepo.deleteById(id);
    }

    public Student assignRoll(Long studentId, Long rollId) {
        Student student = studentRepo.findById(studentId).orElseThrow();
        RollNumber roll = rollRepo.findById(rollId).orElseThrow();

//        student.setRoll(roll);
//        roll.setAssignTo(student.getName());

        rollRepo.save(roll);
        return studentRepo.save(student);
    }
}

