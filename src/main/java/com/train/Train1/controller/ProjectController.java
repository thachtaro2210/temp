package com.train.Train1.controller;

import com.train.Train1.model.Projects;
import com.train.Train1.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class ProjectController {
    private final ProjectService projectService;

    @GetMapping("/projects")
    public String showProjectListPage(Model model, Authentication authentication, @RequestParam(required = false) String search){
        String roleName = authentication.getAuthorities().stream().map(x -> x.getAuthority()).collect(Collectors.joining(","));
        model.addAttribute("name",authentication.getName());
        model.addAttribute("roleName",roleName);
      
        if(search != null && !search.isEmpty()){
            model.addAttribute("projects",projectService.searchByNameOrDescription(search));
            model.addAttribute("searchKeyword", search);
        }else{
            model.addAttribute("projects",projectService.findAll());
        }
        
        return "project-list";
    }
    @GetMapping("/projects/form")
    @PreAuthorize("hasRole('ADMIN')")
    public String showProjectForm(Model model , @RequestParam(required = false) Long id){
        if(id != null){
            Projects projects = projectService.findById(id);
            if(projects == null) model.addAttribute("projects",new Projects());
            else model.addAttribute("projects",projects);
        }
        else model.addAttribute("projects", new Projects());
        return "project-form";
    }
    @PostMapping("/projects")
    @PreAuthorize("hasRole('ADMIN')")
    public String saveProjects(Projects project){
        projectService.upsert(project);
        return "redirect:/projects";
    }
    @PostMapping("/projects/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteProjects(@PathVariable Long id){
        projectService.delete(id);
        return "redirect:/projects";
    }
}
