package com.trackx.tickets.controller;

import com.trackx.tickets.entity.Project;
import com.trackx.tickets.service.ProjectsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/projects")
public class ProjectsController {
    private final ProjectsService service;
    public ProjectsController(ProjectsService service){this.service=service;}

    @PostMapping
    public ResponseEntity<Project> create(@RequestBody Project p){
        return ResponseEntity.ok(service.create(p));
    }
    @GetMapping
    public ResponseEntity<List<Project>> list(){ return ResponseEntity.ok(service.list()); }
    @GetMapping("/{id}")
    public ResponseEntity<Project> get(@PathVariable UUID id){ return ResponseEntity.ok(service.get(id)); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id){ service.delete(id); return ResponseEntity.noContent().build(); }
}
