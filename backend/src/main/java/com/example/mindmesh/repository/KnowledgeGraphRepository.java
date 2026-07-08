package com.example.mindmesh.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mindmesh.entity.KnowledgeGraphEntity;

@Repository
public interface KnowledgeGraphRepository extends JpaRepository<KnowledgeGraphEntity,Long>{

}
