package com.managementsystem.system.management.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.managementsystem.system.management.entity.Subjects;


import javax.security.auth.Subject;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String address;

    // One student has one roll number
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "roll_number_id", referencedColumnName = "id")
    @JsonManagedReference
    private RollNumber rollNumber;

    // One student has many subjects
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private List<Subjects> subjects;
}


