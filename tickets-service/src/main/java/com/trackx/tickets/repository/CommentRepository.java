package com.trackx.tickets.repository;

import com.trackx.tickets.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByTicketId(UUID ticketId);
}
