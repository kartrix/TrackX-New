package com.trackx.tickets.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class Comment {
    @Id
    @GeneratedValue
    private Long id;
    private String author;
    @Column(length=2000)
    private String text;
    private Instant createdAt;

    @ManyToOne
    private Ticket ticket;

    public Comment(){ this.createdAt = Instant.now(); }

    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getAuthor(){return author;}
    public void setAuthor(String a){this.author=a;}
    public String getText(){return text;}
    public void setText(String t){this.text=t;}
    public Instant getCreatedAt(){return createdAt;}
    public void setCreatedAt(Instant i){this.createdAt=i;}
    public Ticket getTicket(){return ticket;}
    public void setTicket(Ticket t){this.ticket=t;}
}
