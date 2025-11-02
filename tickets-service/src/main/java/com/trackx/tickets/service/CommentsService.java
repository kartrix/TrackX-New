package com.trackx.tickets.service;

import com.trackx.tickets.entity.Comment;
import com.trackx.tickets.entity.Ticket;
import com.trackx.tickets.repository.CommentRepository;
import com.trackx.tickets.repository.TicketRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class CommentsService {
    private final CommentRepository commentRepo;
    private final TicketRepository ticketRepo;
    public CommentsService(CommentRepository commentRepo, TicketRepository ticketRepo){
        this.commentRepo = commentRepo; this.ticketRepo = ticketRepo;
    }
    public Comment add(UUID ticketId, Comment comment){
        Ticket t = ticketRepo.findById(ticketId).orElse(null);
        if (t==null) return null;
        comment.setTicket(t);
        return commentRepo.save(comment);
    }
    public List<Comment> list(UUID ticketId){ return commentRepo.findByTicketId(ticketId); }
}
