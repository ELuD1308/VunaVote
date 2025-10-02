package com.ELuD.vunavote.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users", uniqueConstraints = {
        @UniqueConstraint(name = "uk_user_username", columnNames = "username")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;   // e.g., matric number or staff email

    @Column(nullable = false)
    private String password;   // will be encrypted

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;         // STUDENT, ADMIN, STAFF
}

