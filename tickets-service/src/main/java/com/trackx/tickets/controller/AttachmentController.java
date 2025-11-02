package com.trackx.tickets.controller;

import com.trackx.tickets.entity.Attachment;
import com.trackx.tickets.repository.AttachmentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.*;
import java.util.*;

@RestController
@RequestMapping("/attachments")
public class AttachmentController {
    private final AttachmentRepository repo;
    private final Path uploadDir = Paths.get("uploads");
    public AttachmentController(AttachmentRepository repo){
        this.repo = repo;
        try { Files.createDirectories(uploadDir); } catch(Exception e){}
    }

    @PostMapping("/upload")
    public ResponseEntity<Attachment> upload(@RequestParam MultipartFile file) throws Exception {
        if (file==null || file.isEmpty()) return ResponseEntity.badRequest().build();
        String fname = UUID.randomUUID().toString() + "-" + file.getOriginalFilename();
        Path p = uploadDir.resolve(fname);
        Files.copy(file.getInputStream(), p, StandardCopyOption.REPLACE_EXISTING);
        Attachment a = new Attachment();
        a.setFilename(file.getOriginalFilename());
        a.setContentType(file.getContentType());
        a.setSize(file.getSize());
        a.setPath(p.toString());
        repo.save(a);
        return ResponseEntity.ok(a);
    }

    @GetMapping
    public ResponseEntity<List<Attachment>> list(){ return ResponseEntity.ok(repo.findAll()); }
}
