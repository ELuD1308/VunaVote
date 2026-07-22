package com.ELuD.vunavote.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.OffsetDateTime;
import java.util.List;

@Entity
@Table(
        name = "ballots",
        uniqueConstraints = {
                @UniqueConstraint(                                        // one-person-one-ballot per election
                        name = "uk_ballot_election_student",
                        columnNames = { "election_id", "student_id" }
                )
        },
        indexes = {
                @Index(name = "ix_ballot_election", columnList = "election_id"),
                @Index(name = "ix_ballot_student", columnList = "student_id")
        }
)
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Ballot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)          // ballot ties to election
    @JoinColumn(
            name = "election_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_ballot_election")
    )
    private Election election;

    @ManyToMany(fetch = FetchType.LAZY )          // ballot belongs to a specific student
    @JoinColumn(
            name = "student_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_ballot_student")
    )
    private List<Student> student;

    @Column(nullable = false)                                     // when the ballot was CAST (set when voting completes)
    private OffsetDateTime castAt;
}
