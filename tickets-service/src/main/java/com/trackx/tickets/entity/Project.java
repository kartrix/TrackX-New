package com.trackx.tickets.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
public class Project {
    @Id
    private UUID id;
    private String name;
    private String description;

    public Project(){
        this.id = UUID.randomUUID();
    }
    public UUID getId(){return id;}
    public void setId(UUID id){this.id=id;}
    public String getName(){return name;}
    public void setName(String n){this.name=n;}
    public String getDescription(){return description;}
    public void setDescription(String d){this.description=d;}
}
