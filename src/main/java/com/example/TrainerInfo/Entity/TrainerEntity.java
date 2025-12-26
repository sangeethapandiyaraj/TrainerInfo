package com.example.TrainerInfo.Entity;
import jakarta.persistence.*;

@Entity
@Table(name = "trainer_info")
public class TrainerEntity {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer id;
private String name;
private String course;
private Integer experience;

    // Getters and Setters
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
}

