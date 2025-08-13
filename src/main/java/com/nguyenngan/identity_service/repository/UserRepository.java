package com.nguyenngan.identity_service.repository;

import com.nguyenngan.identity_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    boolean existsUsersByUsername(String username);
    List<User> id(String id);
}
