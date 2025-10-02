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
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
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

    @Column(columnDefinition = "TEXT")                            // optional manifesto
    private String manifesto;

    @Column(nullable = false)                                     // allow disqualification if rules broken
    private boolean disqualified;
}
