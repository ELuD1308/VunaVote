package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.*;
import com.ELuD.vunavote.enums.Role;
import com.ELuD.vunavote.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VoteServiceTest {

    @Mock
    private VoteRepo voteRepo;

    @Mock
    private StudentRepo studentRepo;

    @Mock
    private ElectionRepo electionRepo;

    @Mock
    private CandidateRepo candidateRepo;

    @InjectMocks
    private VoteServiceImpl voteService;

    private Student testStudent;
    private Election testElection;
    private Candidate testCandidate;
    private Vote testVote;

    @BeforeEach
    void setUp() {
        testStudent = Student.builder()
                .id(1L)
                .matricNo("VUG/SEN/23/9430")
                .firstName("John")
                .lastName("Doe")
                .email("john@test.com")
                .build();

        testElection = Election.builder()
                .id(1L)
                .title("General Election 2025")
                .build();

        testCandidate = Candidate.builder()
                .id(1L)
                .student(testStudent)
                .election(testElection)
                .build();

        testVote = Vote.builder()
                .id(1L)
                .student(testStudent)
                .election(testElection)
                .candidate(testCandidate)
                .build();
    }

    @Test
    void testCastVoteSuccess() {
        when(studentRepo.findByMatricNo("VUG/SEN/23/9430")).thenReturn(Optional.of(testStudent));
        when(electionRepo.findByTitle("General Election 2025")).thenReturn(Optional.of(testElection));
        when(candidateRepo.findByStudentId(1L)).thenReturn(Optional.of(testCandidate));
        when(voteRepo.existsByStudentAndElection(testStudent, testElection)).thenReturn(false);
        when(voteRepo.save(any(Vote.class))).thenReturn(testVote);

        Vote result = voteService.castVote("VUG/SEN/23/9430", "General Election 2025", "John", "Doe");

        assertNotNull(result);
        assertEquals(testStudent.getId(), result.getStudent().getId());
        verify(voteRepo, times(1)).save(any(Vote.class));
    }

    @Test
    void testCastVoteStudentNotFound() {
        when(studentRepo.findByMatricNo("INVALID")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () ->
                voteService.castVote("INVALID", "General Election 2025", "John", "Doe")
        );
    }

    @Test
    void testCastVoteAlreadyVoted() {
        when(studentRepo.findByMatricNo("VUG/SEN/23/9430")).thenReturn(Optional.of(testStudent));
        when(electionRepo.findByTitle("General Election 2025")).thenReturn(Optional.of(testElection));
        when(voteRepo.existsByStudentAndElection(testStudent, testElection)).thenReturn(true);

        assertThrows(RuntimeException.class, () ->
                voteService.castVote("VUG/SEN/23/9430", "General Election 2025", "John", "Doe")
        );
    }

    @Test
    void testGetVotesByStudent() {
        when(studentRepo.findByMatricNo("VUG/SEN/23/9430")).thenReturn(Optional.of(testStudent));
        when(voteRepo.findByStudentId(1L)).thenReturn(List.of(testVote));

        List<Vote> result = voteService.getVotesByStudent("VUG/SEN/23/9430");

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(voteRepo, times(1)).findByStudentId(1L);
    }

    @Test
    void testGetVotesByElection() {
        when(voteRepo.findByElectionId(1L)).thenReturn(List.of(testVote));

        List<Vote> result = voteService.getVotesByElection(1L);

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(voteRepo, times(1)).findByElectionId(1L);
    }

    @Test
    void testFindByElection() {
        when(voteRepo.findByElectionId(1L)).thenReturn(List.of(testVote));

        List<Vote> result = voteService.findByElection(1L);

        assertNotNull(result);
        assertEquals(1, result.size());
    }
}
