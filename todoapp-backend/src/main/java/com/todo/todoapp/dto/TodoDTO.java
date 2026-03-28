package com.todo.todoapp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Data //To create getter and setter methods
@NoArgsConstructor //To create no arg constructor
@AllArgsConstructor //To create all arg's constructor
public class TodoDTO {

    private Long id;
    private String title;
    @JsonProperty(defaultValue = "false")
    private boolean completed;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

}//class
