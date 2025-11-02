package com.trackx.tickets.service;

import com.trackx.tickets.entity.Ticket;
import com.trackx.tickets.entity.Project;
import com.trackx.tickets.repository.TicketRepository;
import com.trackx.tickets.repository.ProjectRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class TicketsService {
    private final TicketRepository ticketRepo;
    private final ProjectRepository projectRepo;
    public TicketsService(TicketRepository ticketRepo, ProjectRepository projectRepo){
        this.ticketRepo=ticketRepo; this.projectRepo=projectRepo;
    }
    public Ticket create(Ticket t){
        if (t.getProject()!=null && t.getProject().getId()!=null){
            Project p = projectRepo.findById(t.getProject().getId()).orElse(null);
            t.setProject(p);
        }
        return ticketRepo.save(t);
    }
    public Ticket update(UUID id, Ticket update){
        Ticket existing = ticketRepo.findById(id).orElse(null);
        if (existing==null) return null;
        if (update.getTitle()!=null) existing.setTitle(update.getTitle());
        if (update.getDescription()!=null) existing.setDescription(update.getDescription());
        if (update.getStatus()!=null) existing.setStatus(update.getStatus());
        existing.setUpdatedAt(java.time.Instant.now());
        return ticketRepo.save(existing);
    }
    public void delete(UUID id){ ticketRepo.deleteById(id); }
    public Ticket get(UUID id){ return ticketRepo.findById(id).orElse(null); }
    public List<Ticket> list(){ return ticketRepo.findAll(); }
    public List<Ticket> listByProject(UUID pid){ return ticketRepo.findByProjectId(pid); }
}
