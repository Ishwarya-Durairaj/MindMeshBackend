package com.example.mindmesh.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mindmesh.entity.systemAccountEntity;

@Repository
public interface systemAccountRepository extends JpaRepository<systemAccountEntity, Long>{
}
