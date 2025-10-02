package com.ELuD.vunavote.repository;

import com.ELuD.vunavote.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepo extends JpaRepository<Student, Long> {
    List<Student> findByDepartmentId(Long departmentId);

    Student registerStudent(Student student);

    @Override
    Optional<Student> findById(Long id);

    Optional<Student> findByMatricNo(String matricNo);
}
