package com.example.TrainerInfo.Pojo;

import com.example.TrainerInfo.Entity.AddressEntity;

public class TrainerPojo {
    private Integer id;
    private String name;
    private String course;
    private Integer experience;
    private AddressPojo address;

    public TrainerPojo() {

    }

    public TrainerPojo(Integer id, String name, String course, Integer experience, AddressPojo address) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.experience = experience;
        this.address = address;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public Integer getExperience() {
        return experience;
    }

    public void setExperience(Integer experience) {
        this.experience = experience;
    }

    public AddressPojo getAddress() {
        return address;
    }

    public void setAddress(AddressPojo address) {
        this.address = address;
    }
}

