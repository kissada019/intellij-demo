package com.kongruksiam.crudapi.entity.user;

public class UserDTO {
    private Integer id;
    private String fullName;

    public UserDTO(Integer id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
}