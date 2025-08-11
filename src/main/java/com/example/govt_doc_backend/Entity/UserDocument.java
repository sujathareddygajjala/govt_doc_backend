package com.example.govt_doc_backend.Entity;

import jakarta.persistence.*;

@Entity
public class UserDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String filePath;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private UserEntity owner;

    private String sharedWithEmail;

    // Constructors
    public UserDocument() {
    }

    public UserDocument(Long id) {
        this.id = id;
    }

    // Getters & Setters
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

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public UserEntity getOwner() {
        return owner;
    }

    public void setOwner(UserEntity owner) {
        this.owner = owner;
    }

    public String getSharedWithEmail() {
        return sharedWithEmail;
    }

    public void setSharedWithEmail(String sharedWithEmail) {
        this.sharedWithEmail = sharedWithEmail;
    }

    @Override
    public String toString() {
        return "UserDocument{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", filePath='" + filePath + '\'' +
                ", owner=" + owner +
                ", sharedWithEmail='" + sharedWithEmail + '\'' +
                '}';
    }
}
