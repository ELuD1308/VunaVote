package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Student;

import java.util.List;
import java.util.Optional;

public interface StudentService {

    Student registerStudent(Student student);

    Optional<Student> findById(Long id);

    Optional<Student> findByMatricNo(String matricNo);

    List<Student> getAllStudents();

    List<Student> getStudentsByDepartment(Long departmentId);

    Student updateStudent(String matricNo, Student updatedStudent);

    void deleteStudent(String matricNo);

    boolean isEligibleToVote(Long studentId, Long electionId);
}
