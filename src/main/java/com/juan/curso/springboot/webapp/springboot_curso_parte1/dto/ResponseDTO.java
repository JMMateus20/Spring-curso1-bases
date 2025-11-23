package com.juan.curso.springboot.webapp.springboot_curso_parte1.dto;

import com.juan.curso.springboot.webapp.springboot_curso_parte1.model.User;

public class ResponseDTO {

    private String title;
    private User user;

    public ResponseDTO() {
    }

    public ResponseDTO(String title, User user) {
        this.title = title;
        this.user = user;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
