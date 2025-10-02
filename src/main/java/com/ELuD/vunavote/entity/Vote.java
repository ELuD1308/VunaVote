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
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Vote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)          // part of a specific ballot
    @JoinColumn(
            name = "ballot_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_vote_ballot")
    )
    private Ballot ballot;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)          // vote is for a particular position on that ballot
    @JoinColumn(
            name = "position_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_vote_position")
    )
    private Position position;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)          // chosen candidate
    @JoinColumn(
            name = "candidate_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_vote_candidate")
    )
    private Candidate candidate;

    @Column(nullable = true)                                      // optional: ranked voting (1,2,3…). null if not used
    private Integer rank;
}
