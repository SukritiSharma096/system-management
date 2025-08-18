package com.managementsystem.system.management.controller;


import com.managementsystem.system.management.entity.RollNumber;
import com.managementsystem.system.management.service.RollNumberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rollNumber")
@CrossOrigin("*")
public class RollNumberController {

    @Autowired
    private RollNumberService rollService;

    @GetMapping("/all")
    public List<RollNumber> getAllRollNumbers() {
        return rollService.getAllRollNumbers();
    }

    @GetMapping("/{id}")
    public RollNumber getRollNumber(@PathVariable Long id) {
        return rollService.getRollNumber(id);
    }

    @PostMapping("/add")
    public RollNumber createRollNumber(@RequestBody RollNumber rollNumber) {
        return rollService.saveRollNumber(rollNumber);
    }

    @PutMapping("/{id}")
    public RollNumber updateRollNumber(@PathVariable Long id, @RequestBody RollNumber rollNumber) {
        return rollService.updateRollNumber(id, rollNumber);
    }

    @DeleteMapping("/{id}")
    public void deleteRollNumber(@PathVariable Long id) {
        rollService.deleteRollNumber(id);
    }
}

