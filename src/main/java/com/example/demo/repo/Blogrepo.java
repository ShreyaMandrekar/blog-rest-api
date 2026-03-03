package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Blog;

@Repository
public interface Blogrepo extends JpaRepository<Blog, Integer>{
public List<Blog> findByUsername(String username);
}
