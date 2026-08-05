package com.restaurant.backend.user.repository;

import com.restaurant.backend.user.entity.Role;
import com.restaurant.backend.user.enums.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
//    Find a role by its name (CUSTOMER, ADMIN, STAFF...)
    Optional<Role> findByRoleName(RoleName roleName);
}
