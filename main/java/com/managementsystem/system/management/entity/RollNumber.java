package com.managementsystem.system.management.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "roll_numbers")
public class RollNumber {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long rollNumber;
//    private String assignTo;

//    @OneToOne(mappedBy = "roll")
//    @JsonBackReference
//    private Student student;
@OneToOne(mappedBy = "rollNumber")
@JsonBackReference
private Student student;
}
