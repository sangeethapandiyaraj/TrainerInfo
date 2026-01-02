package com.example.TrainerInfo.Entity;
import com.example.TrainerInfo.Pojo.AddressPojo;
import jakarta.persistence.*;

@Entity
@Table(name = "trainer_info")
public class TrainerEntity {
@Id
//@GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer id;
private String name;
private String course;
private Integer experience;
@OneToOne(cascade = CascadeType.ALL)
@JoinColumn(name="address_id")
private AddressEntity address;
    public TrainerEntity() {

    }
    public TrainerEntity(Integer id, String name, String course, Integer experience, AddressEntity address) {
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

    public AddressEntity getAddress() {
        return address;
    }

    public void setAddress(AddressEntity address) {
        this.address = address;
    }
}

