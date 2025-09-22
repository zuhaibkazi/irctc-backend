package com.project.irctc.Repos;

import com.project.irctc.Entity.Roles;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepo extends JpaRepository<Roles,String> {

    public Optional<Roles> findByName(String username);

    public boolean existsByName(String name);
}
