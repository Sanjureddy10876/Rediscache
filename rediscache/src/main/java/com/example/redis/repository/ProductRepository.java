package com.example.redis.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.redis.entity.SearchEntity;

@Repository
public interface ProductRepository extends JpaRepository<SearchEntity, Long> {

}
