package com.example.govt_doc_backend.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.govt_doc_backend.Entity.UserDocument;

import java.util.List;

public interface DocumentRepo extends JpaRepository<UserDocument, Long> {
    List<UserDocument> findByOwnerId(Long userId);
    List<UserDocument> findBySharedWithEmail(String email);
}
