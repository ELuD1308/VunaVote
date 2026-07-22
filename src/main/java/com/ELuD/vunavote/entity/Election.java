package com.ELuD.vunavote.entity;

import com.ELuD.vunavote.enums.ElectionStatus;
import com.ELuD.vunavote.enums.ElectionType;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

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
    private String title;

    @Enumerated(EnumType.STRING)                // stores 'GENERAL' or 'DEPARTMENTAL' as text
    @Column(nullable = false, length = 20)
    private ElectionType type;

    @Enumerated(EnumType.STRING)                // lifecycle: PENDING, STARTED, ENDED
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

    @ManyToOne(fetch = FetchType.LAZY, optional = false) // who created it (audit)
    @JoinColumn(
            name = "started_by_staff_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_election_staff_initiator")
    )
    private Staff startedBy;

    @ManyToOne(fetch = FetchType.LAZY, optional = false) // who created it (audit)
    @JoinColumn(
            name = "ended_by_staff_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_election_staff_terminator")
    )
    private Staff endedBy;

    @Column(nullable = false)
    private boolean showLiveResults;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime opensAt;

    @Column(nullable = false)
    private LocalDateTime closesAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public ElectionType getType() {
        return type;
    }

    public void setType(ElectionType type) {
        this.type = type;
    }

    public ElectionStatus getStatus() {
        return status;
    }

    public void setStatus(ElectionStatus status) {
        this.status = status;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Staff getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Staff createdBy) {
        this.createdBy = createdBy;
    }

    public Staff getStartedBy() {
        return startedBy;
    }

    public void setStartedBy(Staff startedBy) {
        this.startedBy = startedBy;
    }

    public Staff getEndedBy() {
        return endedBy;
    }

    public void setEndedBy(Staff endedBy) {
        this.endedBy = endedBy;
    }

    public boolean isShowLiveResults() {
        return showLiveResults;
    }

    public void setShowLiveResults(boolean showLiveResults) {
        this.showLiveResults = showLiveResults;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getOpensAt() {
        return opensAt;
    }

    public void setOpensAt(LocalDateTime opensAt) {
        this.opensAt = opensAt;
    }

    public LocalDateTime getClosesAt() {
        return closesAt;
    }

    public void setClosesAt(LocalDateTime closesAt) {
        this.closesAt = closesAt;
    }
}
