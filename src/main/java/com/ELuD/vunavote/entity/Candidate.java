package com.ELuD.vunavote.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "candidates",
        uniqueConstraints = {
                @UniqueConstraint(                                        // same student can't be added twice to same position
                        name = "uk_candidate_position_student",
                        columnNames = { "position_id", "student_id" }
                )
        },
        indexes = {
                @Index(name = "ix_candidate_position", columnList = "position_id"),
                @Index(name = "ix_candidate_student", columnList = "student_id")
        }
)

@NoArgsConstructor @AllArgsConstructor
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)          // candidate is for a specific position
    @JoinColumn(
            name = "position_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_candidate_position")
    )
    private Position position;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)          // candidate is a student (NOT an admin)
    @JoinColumn(
            name = "student_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_candidate_student")
    )
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)          // candidate is a student (NOT an admin)
    @JoinColumn(
            name = "election_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_candidate_election")
    )
    private Election election;

    @Column(columnDefinition = "TEXT")                            // optional manifesto
    private String manifesto;

    @Column(nullable = false)                                     // allow disqualification if rules broken
    private boolean disqualified = false;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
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

    public String getManifesto() {
        return manifesto;
    }

    public void setManifesto(String manifesto) {
        this.manifesto = manifesto;
    }

    public boolean isDisqualified() {
        return disqualified;
    }

    public void setDisqualified(boolean disqualified) {
        this.disqualified = disqualified;
    }
}
