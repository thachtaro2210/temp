package com.train.Train1.repository;

import com.train.Train1.model.Projects;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Projects ,Long> {
    @Query("SELECT p FROM Projects p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR CAST(p.budget AS string) LIKE CONCAT('%', :keyword, '%')")
    List<Projects> searchByNameOrDescription(@Param("keyword") String keyword);
}
