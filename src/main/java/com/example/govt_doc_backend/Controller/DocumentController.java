package com.example.govt_doc_backend.Controller;

import com.example.govt_doc_backend.Entity.UserDocument;
import com.example.govt_doc_backend.Entity.UserEntity;
import com.example.govt_doc_backend.Service.DocumentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = "http://localhost:3000")
public class DocumentController {
    @Autowired
    private DocumentService docService;

    private UserEntity getSessionUser(HttpSession session) {
        return (UserEntity) session.getAttribute("user");
    }

    @PostMapping("/upload")
    public ResponseEntity<UserDocument> upload(@RequestParam("file") MultipartFile file, HttpSession session) throws IOException {
        return ResponseEntity.ok(docService.uploadDocument(file, getSessionUser(session)));
    }

    @GetMapping("/my")
    public ResponseEntity<List<UserDocument>> myDocs(HttpSession session) {
        return ResponseEntity.ok(docService.getUserDocuments(getSessionUser(session)));
    }

    @PostMapping("/share")
    public ResponseEntity<UserDocument> share(@RequestBody Map<String, String> req) {
        Long docId = Long.parseLong(req.get("docId"));
        String email = req.get("email");
        return ResponseEntity.ok(docService.shareDocument(docId, email));
    }

    @GetMapping("/file/{fileName:.+}")
    public ResponseEntity<Resource> serveFile(@PathVariable String fileName) throws IOException {
        Path path = Paths.get("uploads").resolve(fileName).normalize();
        Resource resource = new UrlResource(path.toUri());
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }
}
