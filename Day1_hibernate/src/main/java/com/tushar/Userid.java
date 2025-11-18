package com.tushar;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "user")
public class Userid {
    @Id
    private String id;
    @Column(name = "pass")
    private String pass;

    // 🔹 Default constructor (required by Hibernate)
    public Userid() {
        super();
    }

    // 🔹 Parameterized constructor (String, String)
    public Userid(String id, String pass) {
        this.id = id;
        this.pass = pass;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }
}
