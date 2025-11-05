package com.example.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import javax.persistence.Entity;
import javax.persistence.ManyToOne;
import java.time.LocalDate;

@Entity
public class Borrow extends PanacheEntity {
    @ManyToOne
    public Book book;
    @ManyToOne
    public Student student;
    public LocalDate borrowDate;
    public LocalDate returnDate;
    public boolean returned;
}
