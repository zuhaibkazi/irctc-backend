package com.project.irctc.DTO;

import com.project.irctc.Entity.Roles;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

import java.util.ArrayList;
import java.util.List;

public class UserDTO {
    private Long id;

    @NotNull(message = "name is must")
    private String name;
    @NotNull(message = "email is a must")
    @Length(min = 8,max = 30,message = "min 8 chars and max 20 email is must")
    private String email;
    @NotNull
    private String password;
    private List<Roles> roles = new ArrayList<>();
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Roles> getRoles() {
        return roles;
    }

    public void setRoles(List<Roles> roles) {
        this.roles = roles;
    }


}
