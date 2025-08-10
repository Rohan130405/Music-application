package com.example.music.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.music.entity.Users;

@Repository
public interface UserRepository extends JpaRepository<Users, String> {
	Optional<Users> findByUserid(String userid);
}