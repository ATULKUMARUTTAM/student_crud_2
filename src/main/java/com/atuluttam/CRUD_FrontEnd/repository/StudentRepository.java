package com.atuluttam.CRUD_FrontEnd.repository;

import com.atuluttam.CRUD_FrontEnd.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<Student, Long> {
}
