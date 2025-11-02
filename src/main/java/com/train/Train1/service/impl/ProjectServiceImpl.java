package com.train.Train1.service.impl;

import com.train.Train1.model.Projects;
import com.train.Train1.repository.ProjectRepository;
import com.train.Train1.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {


    private final ProjectRepository projectRepository;

    @Override
    public void upsert(Projects projects){
        projectRepository.save(projects);
    }
    @Override
    public void delete(Long id){
        projectRepository.deleteById(id);
    }
    @Override
    public List<Projects> findAll(){
        return projectRepository.findAll();
    }
    @Override
    public Projects findById(Long id){
        return projectRepository
                .findById(id)
                .orElse(null);
    }
    @Override
    public List<Projects> searchByNameOrDescription(String keyword){
        return projectRepository.searchByNameOrDescription(keyword);
    }
}
