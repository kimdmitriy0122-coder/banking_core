package org.example.banking_core.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.type.UserStatus;
import org.example.banking_core.domain.type.UserType;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "users", uniqueConstraints = {
        @UniqueConstraint(name = "unq_users_username",
                columnNames = "username")
}, check = {
        @CheckConstraint(name = "chk_user_type_username", constraint = "(user_type = 'SERVICE' AND username LIKE 'SRV_%') OR (user_type = 'HUMAN' AND username NOT LIKE 'SRV_%'))"),
        @CheckConstraint(name = "chk_human_first_name", constraint = "user_type = 'SERVICE' OR (first_name IS NOT NULL AND TRIM(first_name) != '')"),
        @CheckConstraint(name = "chk_human_last_name", constraint = "user_type = 'SERVICE' OR (last_name IS NOT NULL AND TRIM(last_name) != '')")
})
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    @Column(length = 100, nullable = false)
    String username;

    @Column(nullable = false)
    String password;

    @Column(name = "first_name", length = 30)
    String firstName;

    @Column(name = "last_name", length = 30)
    String lastName;

    @Column(length = 254)
    String email;

    @Version
    Long version;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    Instant updatedAt;

    @Column(name = "user_type", nullable = false, length = 30)
    @Enumerated(EnumType.STRING)
    UserType userType;

    @Column(nullable = false, name = "user_status", length = 30)
    @Enumerated(EnumType.STRING)
    UserStatus userStatus = UserStatus.ACTIVE;

}
