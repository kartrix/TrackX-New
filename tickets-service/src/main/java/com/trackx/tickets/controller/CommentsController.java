package com.trackx.tickets.controller;

import com.trackx.tickets.entity.Comment;
import com.trackx.tickets.service.CommentsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/comments")
public class CommentsController {
    private final CommentsService service;
    public CommentsController(CommentsService service){this.service=service;}
    @PostMapping("/ticket/{ticketId}")
    public ResponseEntity<Comment> add(@PathVariable UUID ticketId, @RequestBody Comment c){
        Comment added = service.add(ticketId, c);
        if (added==null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(added);
    }
    @GetMapping("/ticket/{ticketId}")
    public ResponseEntity<List<Comment>> list(@PathVariable UUID ticketId){
        return ResponseEntity.ok(service.list(ticketId));
    }
}
