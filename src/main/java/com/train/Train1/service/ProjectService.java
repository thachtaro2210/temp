package com.train.Train1.service;

import com.train.Train1.model.Projects;

import java.util.List;

public interface ProjectService {
    void upsert(Projects projects);

    void delete(Long id);

    List<Projects> findAll();

    Projects findById(Long id);

    List<Projects> searchByNameOrDescription(String keyword);
}
