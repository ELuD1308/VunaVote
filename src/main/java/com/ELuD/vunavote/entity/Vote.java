package com.ELuD.vunavote.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "votes",
        uniqueConstraints = {
                @UniqueConstraint(                                        // prevents duplicate vote for the same candidate in same position/ballot
                        name = "uk_vote_ballot_position_candidate",
                        columnNames = { "ballot_id", "position_id", "candidate_id" }
                )
        },
        indexes = {
                @Index(name = "ix_vote_ballot", columnList = "ballot_id"),
                @Index(name = "ix_vote_position", columnList = "position_id"),
                @Index(name = "ix_vote_candidate", columnList = "candidate_id")
        }
)
@NoArgsConstructor @AllArgsConstructor
public class Vote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)          // part of a specific ballot
    @JoinColumn(
            name = "ballot_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_vote_ballot")
    )
    private Ballot ballot;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)          // candidate is a student (NOT an admin)
    @JoinColumn(
            name = "student_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_vote_student")
    )
    private Student student;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)          // candidate is a student (NOT an admin)
    @JoinColumn(
            name = "election_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_vote_election")
    )
    private Election election;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)          // vote is for a particular position on that ballot
    @JoinColumn(
            name = "position_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_vote_position")
    )
    private Position position;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)          // chosen candidate
    @JoinColumn(
            name = "candidate_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_vote_candidate")
    )
    private Candidate candidate;

    @Column(nullable = true)                                      // optional: ranked voting (1,2,3…). null if not used
    private Integer rank;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Ballot getBallot() {
        return ballot;
    }

    public void setBallot(Ballot ballot) {
        this.ballot = ballot;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Election getElection() {
        return election;
    }

    public void setElection(Election election) {
        this.election = election;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public Candidate getCandidate() {
        return candidate;
    }

    public void setCandidate(Candidate candidate) {
        this.candidate = candidate;
    }

    public Integer getRank() {
        return rank;
    }

    public void setRank(Integer rank) {
        this.rank = rank;
    }
}
