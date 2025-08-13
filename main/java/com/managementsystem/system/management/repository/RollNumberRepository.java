package com.managementsystem.system.management.repository;


import com.managementsystem.system.management.entity.RollNumber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RollNumberRepository extends JpaRepository<RollNumber, Long> {
}
