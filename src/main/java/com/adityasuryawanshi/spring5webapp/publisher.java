package com.adityasuryawanshi.spring5webapp;

import jakarta.persistence.*;

@Entity
public class publisher {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;
    private String addressLine1;
    private String city;
    private String state;

    // Standard empty constructor that Hibernate needs
    public publisher() {
    }

    // Constructor to make it easy to add data later
    public publisher(String name, String addressLine1, String city, String state) {
        this.name = name;
        this.addressLine1 = addressLine1;
        this.city = city;
        this.state = state;
    }

    // Getters and Setters (The knobs to read and write data)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddressLine1() { return addressLine1; }
    public void setAddressLine1(String addressLine1) { this.addressLine1 = addressLine1; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    // Lecture 5 rules: equal if they have the same database ID
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        publisher p = (publisher) o;
        return id != null ? id.equals(p.id) : p.id == null;
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    // Helps print readable text to the console if you test it
    @Override
    public String toString() {
        return "publisher{" + "id=" + id + ", name='" + name + '\'' + '}';
    }
}