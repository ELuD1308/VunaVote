package com.ELuD.vunavote.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "positions",
        uniqueConstraints = {
                @UniqueConstraint(                                        // no duplicate position names inside same election
                        name = "uk_position_election_name",
                        columnNames = { "election_id", "name" }
                )
        },
        indexes = {
                @Index(name = "ix_position_election", columnList = "election_id")
        }
)
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Position {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)          // positions belong to an election
    @JoinColumn(
            name = "election_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_position_election")
    )
    private Election election;

    @Column(nullable = false, length = 100)                       // e.g., "President", "Secretary"
    private String name;

    @Column(nullable = false)                                     // how many candidates a voter may choose in this position
    private int maxSelections;                                    // e.g., 1 for President; >1 for council seats

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Election getElection() {
        return election;
    }

    public void setElection(Election election) {
        this.election = election;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMaxSelections() {
        return maxSelections;
    }

    public void setMaxSelections(int maxSelections) {
        this.maxSelections = maxSelections;
    }
}

