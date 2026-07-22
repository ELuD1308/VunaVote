//package com.ELuD.vunavote.service;
//
//import com.ELuD.vunavote.entity.Student;
//import com.ELuD.vunavote.entity.Vote;
//
//import java.util.List;
//import java.util.Optional;
//
//public interface StudentService {
////
////    Student registerStudent(Student student);
////
////    Optional<Student> findById(Long id);
////
////    Optional<Student> findByMatricNo(String matricNo);
////
////    List<Student> getAllStudents();
////
////    List<Student> getStudentsByDepartment(Long departmentId);
////
////    Student updateStudent(String matricNo, Student updatedStudent);
////
////    void deleteStudent(String matricNo);
////
////    boolean isEligibleToVote(Long studentId, Long electionId);
////
////    Student findByUsername(String email);
//
//        Optional<Student> findByMatricNo(String matricNo);
//
//        List<String> getAvailableElections(String matricNo);
//
//        Vote castVote(String matricNo, Long candidateId);
//    }
//
//}

package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.Election;
import com.ELuD.vunavote.entity.Student;
import com.ELuD.vunavote.entity.Vote;

import java.util.List;
import java.util.Optional;

public interface StudentService {

    Optional<Student> findByMatricNo(String matricNo);

    Student registerStudent(Student student);

    List<Election> getAvailableElections(String matricNo);

    Vote castVote(String matricNo, Long candidateId, Long electionId, Long positionId, Long ballotId);

    List<Vote> getVotesByStudent(String matricNo);

    Student findByEmail(String email);

    List<Student> getAllStudents();
}
 