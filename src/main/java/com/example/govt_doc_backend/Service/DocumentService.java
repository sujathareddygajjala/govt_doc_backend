package com.example.govt_doc_backend.Service;

import com.example.govt_doc_backend.Entity.UserDocument;
import com.example.govt_doc_backend.Entity.UserEntity;
import com.example.govt_doc_backend.Repo.DocumentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
public class DocumentService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Autowired
    private DocumentRepo docRepo;

    public UserDocument uploadDocument(MultipartFile file, UserEntity owner) throws IOException {
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path filePath = Paths.get(uploadDir, fileName);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        UserDocument doc = new UserDocument();
        doc.setName(file.getOriginalFilename());
        doc.setFilePath(filePath.toString());
        doc.setOwner(owner);
        return docRepo.save(doc);
    }

    public List<UserDocument> getUserDocuments(UserEntity user) {
        List<UserDocument> owned = docRepo.findByOwnerId(user.getId());
        List<UserDocument> shared = docRepo.findBySharedWithEmail(user.getEmail());
        owned.addAll(shared);
        return owned;
    }

    public UserDocument shareDocument(Long docId, String email) {
        UserDocument doc = docRepo.findById(docId)
                .orElseThrow(() -> new RuntimeException("Document not found"));
        doc.setSharedWithEmail(email);
        return docRepo.save(doc);
    }
}
