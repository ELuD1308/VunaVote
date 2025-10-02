package com.ELuD.vunavote.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.OffsetDateTime;                 // time with zone offset (safer than bare timestamp)

@Entity
@Table(
        name = "elections",
        indexes = {
                @Index(name = "ix_election_type", columnList = "type"),
                @Index(name = "ix_election_status", columnList = "status"),
                @Index(name = "ix_election_department", columnList = "department_id")
        }
)
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Election {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)     // e.g., "SUG President 2025"
    private String name;

    @Enumerated(EnumType.STRING)                // stores 'GENERAL' or 'DEPARTMENTAL' as text
    @Column(nullable = false, length = 20)
    private ElectionType type;

    @Enumerated(EnumType.STRING)                // lifecycle: DRAFT, STARTED, ENDED
    @Column(nullable = false, length = 20)
    private ElectionStatus status;

    @ManyToOne(fetch = FetchType.LAZY)          // only set for DEPARTMENTAL elections
    @JoinColumn(
            name = "department_id",
            foreignKey = @ForeignKey(name = "fk_election_department")
    )
    private Department department;              // null for GENERAL elections

    @ManyToOne(fetch = FetchType.LAZY, optional = false) // who created it (audit)
    @JoinColumn(
            name = "created_by_staff_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_election_staff_creator")
    )
    private Staff createdBy;                    // only staff can create GENERAL; dept: staff or admin (enforced in service)

    @Column(nullable = false)                   // staff-controlled visibility of live results
    private boolean showLiveResults;

    @Column(nullable = true)                    // planned open time (optional)
    private OffsetDateTime opensAt;

    @Column(nullable = true)                    // planned close time (optional)
    private OffsetDateTime closesAt;
}
