package com.dhanraj.model;
 

 

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity 
public class Tag {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToMany(mappedBy = "tags")
    @JsonManagedReference
    @JsonIgnore
    private Set<Contact> contacts;
    
    
    
 // No-arg constructor
    public Tag() {}

    // All-arg constructor
    public Tag(Long id, String name, Set<Contact> contacts) {
        this.id = id;
        this.name = name;
        this.contacts = contacts;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Set<Contact> getContacts() { return contacts; }
    public void setContacts(Set<Contact> contacts) { this.contacts = contacts; }

    // ✅ Manual Builder
    public static class Builder {
        private Long id;
        private String name;
        private Set<Contact> contacts;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder contacts(Set<Contact> contacts) {
            this.contacts = contacts;
            return this;
        }

        public Tag build() {
            return new Tag(id, name, contacts);
        }
    }

    // Static method to start building
    public static Builder builder() {
        return new Builder();
    }
    
    
    
    
}

