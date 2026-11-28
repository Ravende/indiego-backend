package com.ravende.indiego.domain.user;

import com.ravende.indiego.global.entity.BaseTimeEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users",
    uniqueConstraints = @UniqueConstraint(
        name = "uk_users_social_provider_social_id",
        columnNames = {"social_provider", "social_id"}
    )
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
public class User extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String email;

    private String name;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    @Column(name = "social_provider", nullable = false)
    private String socialProvider;

    @Column(name = "social_id", nullable = false)
    private String socialId;
}
