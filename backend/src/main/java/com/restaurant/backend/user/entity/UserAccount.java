package com.restaurant.backend.user.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.restaurant.backend.auth.entity.Otp;
import com.restaurant.backend.common.entity.BaseEntity;
import com.restaurant.backend.user.enums.UserStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "user_accounts")
public class UserAccount extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_account_id")
    private Long userAccountId;

    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "phone_number", unique = true, length = 20)
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "user_status", nullable = false, length = 20)
    private UserStatus userStatus = UserStatus.PENDING_VERIFICATION;

    // FK tham chiếu đến cột role_id bảng roles
    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    @OneToOne(mappedBy = "userAccount", fetch = FetchType.LAZY)
    private Employee employee;

    @OneToOne(mappedBy = "userAccount", fetch = FetchType.LAZY)
    private Customer customer;

    @OneToOne(mappedBy = "userAccount", fetch = FetchType.LAZY)
    private Otp otp;


}
