package com.gaurav.bookstore.repository;

import com.gaurav.bookstore.entity.Role;
import com.gaurav.bookstore.entity.RoleName;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(RoleName name);
}

