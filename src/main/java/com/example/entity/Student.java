package com.example.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import javax.persistence.Entity;

@Entity
public class Student extends PanacheEntity {
    public String name;
    public String studentId;
    public String email;
}
