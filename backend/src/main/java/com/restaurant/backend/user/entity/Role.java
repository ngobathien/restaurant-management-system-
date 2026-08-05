package com.restaurant.backend.user.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.restaurant.backend.common.entity.BaseEntity;
import com.restaurant.backend.user.enums.RoleName;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(name = "roles")
public class Role extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id")
    private Long roleId;

    @Enumerated(EnumType.STRING)
    @Column(name = "role_name", nullable = false, unique = true, length = 100)
    private RoleName roleName;

    @Column(name = "description", length = 255)
    private String description;

    @JsonManagedReference
    @OneToMany(mappedBy = "role", fetch = FetchType.LAZY)
    private List<UserAccount> userAccounts = new ArrayList<>();


    /*  Sau này sẽ làm, hiện tại không commit file này nữa nhé, cho đến khi code tiếp hoặc có
//    chỉnh sửa */
//    @ManyToMany
//    @JoinTable(
//            name = "role_permissions",
//            joinColumns = @JoinColumn(name="role_id"),
//            inverseJoinColumns = @JoinColumn(name="permission_id")
//    )
//    private Set<Permission> permissions;
}
