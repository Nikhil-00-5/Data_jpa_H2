package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.userEntity;

public interface userRepo extends JpaRepository<userEntity, Integer> {

}
