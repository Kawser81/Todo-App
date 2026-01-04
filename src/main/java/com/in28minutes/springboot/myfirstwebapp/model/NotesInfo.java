package com.in28minutes.springboot.myfirstwebapp.model;

public class NotesInfo {
    private Long id;
    private String title;
    private String content;

    // Constructors
    public NotesInfo() {}

    public NotesInfo(Long id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}