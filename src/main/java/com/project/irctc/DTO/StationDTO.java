package com.project.irctc.DTO;

import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class StationDTO {
    private Long id;


    @NotBlank(message = "Station name is a must")
    @Size(min = 3,max = 10,message = "min size is 3 & max is 10")

    private String name;

    @NotBlank(message = "City name is a must")
    private String city;

    @NotBlank(message = "State name is a must")
    private String state;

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

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }
}
