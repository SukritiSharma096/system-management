package com.managementsystem.system.management.service;



import com.managementsystem.system.management.entity.Subjects;
import com.managementsystem.system.management.repository.RollNumberRepository;
import com.managementsystem.system.management.repository.StudentRepository;
import com.managementsystem.system.management.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepo;

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private RollNumberRepository rollRepo;

    public List<Subjects> getAllSubjects() {
        return subjectRepo.findAll();
    }

    public Subjects getSubjects(Long id) {
        return subjectRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Subject not found"));
    }

    public Subjects saveSubjects(Subjects subjects) {
        return subjectRepo.save(subjects);
    }

    public Subjects updateSubjects(Long id, Subjects subjects) {
        Subjects existing = getSubjects(id);
        existing.setSubjectName(subjects.getSubjectName());
        return subjectRepo.save(existing);
    }


    public void deleteSubject(Long id) {
        subjectRepo.deleteById(id);
    }


}
