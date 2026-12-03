package com.example.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import javax.persistence.Entity;

@Entity
public class Book extends PanacheEntity {
    public String title;
    public String author;
    public String isbn;
    public boolean available;
}
