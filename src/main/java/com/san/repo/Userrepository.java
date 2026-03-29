package com.san.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.san.entity.User;
import org.springframework.stereotype.Repository;

@Repository
public interface Userrepository extends JpaRepository<User, Long>{

    User findByUsername(String email);

    User findByEmail(String email);
}
