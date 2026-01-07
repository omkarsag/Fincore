package com.finstack.fincore.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "users",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "email")
        }
    )
public class User {

    @Id
    private Integer id;


    @Column(name = "firstname")
    @JsonProperty("firstname")
    private String firstName;

    @Column(name = "lastname")
    private String lastName;

    @Column(name = "email", length = 245, unique = true)
    private String email;

    @Column(name = "password", length = 245)
    private String password;

    @Column(
            name = "created_date",
            updatable = false,
            insertable = false
    )
    private LocalDateTime createdDate;

    @Column(
            name = "updated_date",
            updatable = false,
            insertable = false
    )
    private LocalDateTime updated_date;

    public User() {
    }

    public User(int id, String firstName, String lastName, String email, String password, LocalDateTime createdDate, LocalDateTime updated_date) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.createdDate = createdDate;
        this.updated_date = updated_date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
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

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDateTime getUpdated_date() {
        return updated_date;
    }

    public void setUpdated_date(LocalDateTime updated_date) {
        this.updated_date = updated_date;
    }
}
