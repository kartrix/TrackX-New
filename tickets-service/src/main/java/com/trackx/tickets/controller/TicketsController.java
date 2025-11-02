package com.trackx.tickets.controller;

import com.trackx.tickets.entity.Ticket;
import com.trackx.tickets.service.TicketsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tickets")
public class TicketsController {
    private final TicketsService service;
    public TicketsController(TicketsService service){this.service=service;}
    @PostMapping
    public ResponseEntity<Ticket> create(@RequestBody Ticket t){
        return ResponseEntity.ok(service.create(t));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Ticket> update(@PathVariable UUID id, @RequestBody Ticket t){
        Ticket updated = service.update(id, t);
        if (updated==null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id){ service.delete(id); return ResponseEntity.noContent().build(); }
    @GetMapping("/{id}")
    public ResponseEntity<Ticket> get(@PathVariable UUID id){ return ResponseEntity.ok(service.get(id)); }
    @GetMapping
    public ResponseEntity<List<Ticket>> list(@RequestParam(required=false) UUID projectId){
        if (projectId==null) return ResponseEntity.ok(service.list());
        return ResponseEntity.ok(service.listByProject(projectId));
    }
}
