package com.trackx.tickets.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
public class Ticket {
    @Id
    private UUID id;
    private String title;
    @Column(length=2000)
    private String description;
    private String status;
    private Instant createdAt;
    private Instant updatedAt;

    @ManyToOne(cascade = CascadeType.MERGE)
    private Project project;

    public Ticket() {
        this.id = UUID.randomUUID();
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
        this.status = "OPEN";
    }

    // getters/setters omitted for brevity - keep simple
    public UUID getId(){return id;}
    public void setId(UUID id){this.id=id;}
    public String getTitle(){return title;}
    public void setTitle(String t){this.title=t;}
    public String getDescription(){return description;}
    public void setDescription(String d){this.description=d;}
    public String getStatus(){return status;}
    public void setStatus(String s){this.status=s;}
    public Instant getCreatedAt(){return createdAt;}
    public void setCreatedAt(Instant i){this.createdAt=i;}
    public Instant getUpdatedAt(){return updatedAt;}
    public void setUpdatedAt(Instant i){this.updatedAt=i;}
    public Project getProject(){return project;}
    public void setProject(Project p){this.project=p;}
}
