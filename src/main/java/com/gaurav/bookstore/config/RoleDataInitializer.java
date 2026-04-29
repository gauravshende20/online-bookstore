package com.gaurav.bookstore.config;

import com.gaurav.bookstore.entity.Role;
import com.gaurav.bookstore.entity.RoleName;
import com.gaurav.bookstore.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class RoleDataInitializer {

    private final RoleRepository roleRepository;

    @Bean
    ApplicationRunner initializeRoles() {
        return args -> {
            createRoleIfMissing(RoleName.USER, "Default customer role");
            createRoleIfMissing(RoleName.ADMIN, "Administrative role");
        };
    }

    private void createRoleIfMissing(RoleName roleName, String description) {
        if (roleRepository.findByName(roleName).isPresent()) {
            return;
        }

        var role = new Role();
        role.setName(roleName);
        role.setDescription(description);
        roleRepository.save(role);
    }
}

