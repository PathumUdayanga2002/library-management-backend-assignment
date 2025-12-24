package com.library.backend.repository;

import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.library.backend.model.Role;

public interface RoleRepository extends MongoRepository<Role,String> {
    Optional<Role> findByName(String name);
}
