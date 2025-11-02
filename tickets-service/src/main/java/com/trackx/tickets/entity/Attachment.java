package com.trackx.tickets.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class Attachment {
    @Id
    @GeneratedValue
    private Long id;
    private String filename;
    private String contentType;
    private long size;
    private String path;
    private Instant uploadedAt;

    public Attachment(){ this.uploadedAt = Instant.now(); }

    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getFilename(){return filename;}
    public void setFilename(String f){this.filename=f;}
    public String getContentType(){return contentType;}
    public void setContentType(String c){this.contentType=c;}
    public long getSize(){return size;}
    public void setSize(long s){this.size=s;}
    public String getPath(){return path;}
    public void setPath(String p){this.path=p;}
    public Instant getUploadedAt(){return uploadedAt;}
    public void setUploadedAt(Instant i){this.uploadedAt=i;}
}
