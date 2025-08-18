package com.managementsystem.system.management.controller;

import com.managementsystem.system.management.entity.RollNumber;
import com.managementsystem.system.management.entity.Subjects;
import com.managementsystem.system.management.repository.SubjectRepository;
import com.managementsystem.system.management.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SubjectController {

    @Autowired
    private SubjectService subjectService;


    @GetMapping("/all")
    public List<Subjects> getAllSubjects() {
        return subjectService.getAllSubjects();
    }

    @GetMapping("/{id}")
    public Subjects getSubjects(@PathVariable Long id) {
        return subjectService.getSubjects(id);
    }

    @PostMapping("/add")
    public Subjects createSubjects(@RequestBody Subjects subjects) {
        return subjectService.saveSubjects(subjects);
    }

    @PutMapping("/{id}")
    public Subjects updateSubjects(@PathVariable Long id, @RequestBody Subjects subjects) {
        return subjectService.updateSubjects(id, subjects);
    }

    @DeleteMapping("/{id}")
    public void deleteSubject(@PathVariable Long id) {
        subjectService.deleteSubject(id);
    }

}
