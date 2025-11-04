package com.example.a4_praktikos_darbas;

public class Note {
    private String name;
    private String content;
    public Note(String name, String content) {
        this.name = name;
        this.content = content;
    }
    public String getName() {
        return name;
    }
    public String getContent() {
        return content;
    }
    @Override
    public String toString() {
        return name;
    }
}
