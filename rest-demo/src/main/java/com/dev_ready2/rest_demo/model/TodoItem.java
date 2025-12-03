package com.dev_ready2.rest_demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TodoItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;
    //@NotBlank
    private String title;
    //    private boolean done;
    private String done;

    public TodoItem() {
    }

    public TodoItem(String id, String title, String done) {
        this.id = id;
        this.title = title;
        this.done = done;
    }

    @Id
    @GeneratedValue
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String isDone() {
        return done;
    }

    public void setDone(String done) {
        this.done = done;
    }
}
