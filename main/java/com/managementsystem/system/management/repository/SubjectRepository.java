package com.managementsystem.system.management.repository;

import com.managementsystem.system.management.entity.Student;
import com.managementsystem.system.management.entity.Subjects;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubjectRepository extends JpaRepository<Subjects,Long> {
}
