package com.bank.digital.transaction.Reponsitory;

import com.bank.digital.transaction.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
    Long id(Long id);
}
