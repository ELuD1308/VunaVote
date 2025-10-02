package com.ELuD.vunavote.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "students",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_student_matric", columnNames = "matric_no") // one-of-a-kind matric
        },
        indexes = {
                @Index(name = "ix_student_department", columnList = "department_id")     // faster lookups by department
        }
)
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "matric_no", nullable = false, length = 20) // e.g., VUG/SEN/23/9430
    private String matricNo;

    @Column(nullable = false, length = 10)
    private String firstName;

    @Column(nullable = false, length = 10)
    private String lastName;

    @Column(nullable = false, length = 10)
    private String otherName;

    @Column(nullable = false, length = 20)
    private String email;

    @Column(nullable = false, length = 50)     // BCrypt hash (never store plain text)
    private String passwordHash;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)      // each student belongs to a department
    @JoinColumn(
            name = "department_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_student_department")
    )
    private Department department;

    @Column(nullable = false)                   // admins are students with elevated permissions
    private boolean admin;                      // business rule: admins cannot be candidates

    @Column(nullable = false)                   // allow disabling accounts without deletion
    private boolean active;
}

