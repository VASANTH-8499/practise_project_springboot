 package com.example.practise_project;
 
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.*;
@Entity
@Table(name = "studentinfo")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto increment id
    private Long id;
  //  @JsonProperty("student_name")  // 👈 Maps JSON key to Java field
    //@Column(name = "student_name", nullable = false)
    private String name;

    @Column(name = "age", nullable = false)
    private Integer age;

    // --- Getters & Setters ---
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

    public Integer getAge() {
        return age;
    }
    public void setAge(Integer age) {
        this.age = age;
    }
}
