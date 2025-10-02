package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Student;
import com.ELuD.vunavote.repository.StudentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepo studentRepo;

    @Override
    public Student registerStudent(Student student) {
        // Ensure matricNo is unique
        if (studentRepo.findByMatricNo(student.getMatricNo()).isPresent()) {
            throw new IllegalArgumentException("Matric number already exists");
        }
        return studentRepo.save(student);
    }

    @Override
    public Optional<Student> findById(Long id) {
        return studentRepo.findById(id);
    }

    @Override
    public Optional<Student> findByMatricNo(String matricNo) {
        return studentRepo.findByMatricNo(matricNo);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    @Override
    public List<Student> getStudentsByDepartment(Long departmentId) {
        return studentRepo.findByDepartmentId(departmentId);
    }

    @Override
    public Student updateStudent(String matricNo, Student updatedStudent) {
        return studentRepo.findByMatricNo(matricNo)
                .map(student -> {
                    student.setFirstName(updatedStudent.getFirstName());
                    student.setLastName(updatedStudent.getLastName());
                    student.setOtherName(updatedStudent.getOtherName());
                    student.setDepartment(updatedStudent.getDepartment());
                    return studentRepo.save(student);
                })
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));
    }

    @Override
    public void deleteStudent(String matricNo) {
        Student student = studentRepo.findByMatricNo(matricNo)
                        .orElseThrow(() -> new IllegalArgumentException("Student not found"));
        studentRepo.delete(student);
    }

    @Override
    public boolean isEligibleToVote(Long studentId, Long electionId) {
        // For now, just check student exists
        // Later we’ll expand: check election department, already voted, etc.
        return studentRepo.findById(studentId).isPresent();
    }
}
