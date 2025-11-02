package com.trackx.tickets.service;

import com.trackx.tickets.entity.Project;
import com.trackx.tickets.repository.ProjectRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class ProjectsService {
    private final ProjectRepository repo;
    public ProjectsService(ProjectRepository repo){this.repo=repo;}
    public Project create(Project p){ return repo.save(p); }
    public List<Project> list(){ return repo.findAll(); }
    public Project get(UUID id){ return repo.findById(id).orElse(null); }
    public void delete(UUID id){ repo.deleteById(id); }
}
