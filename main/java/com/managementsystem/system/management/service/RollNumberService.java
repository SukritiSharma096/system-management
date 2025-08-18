package com.managementsystem.system.management.service;

import com.managementsystem.system.management.entity.RollNumber;
import com.managementsystem.system.management.repository.RollNumberRepository;
import com.managementsystem.system.management.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RollNumberService {
    @Autowired
    private RollNumberRepository rollRepo;


    @Autowired
    private SubjectRepository subjectRepo;

    public List<RollNumber> getAllRollNumbers() {
        return rollRepo.findAll();
    }

    public RollNumber getRollNumber(Long id) {
        return rollRepo.findById(id).orElseThrow(() -> new RuntimeException("Roll number not found"));
    }

    public RollNumber saveRollNumber(RollNumber rollNumber) {
        return rollRepo.save(rollNumber);
    }

    public RollNumber updateRollNumber(Long id, RollNumber rollNumber) {
        RollNumber existing = getRollNumber(id);
        existing.setRollNumber(rollNumber.getRollNumber());
//        existing.setAssignTo(rollNumber.getAssignTo());
        return rollRepo.save(existing);
    }

    public void deleteRollNumber(Long id) {
        rollRepo.deleteById(id);
    }
}
