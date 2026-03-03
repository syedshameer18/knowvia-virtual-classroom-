package com.knowvia.knowvia.controller;

import java.io.File;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.knowvia.knowvia.entity.StudyMaterial;
import com.knowvia.knowvia.repository.StudyMaterialRepository;

@RestController
@RequestMapping("/api/materials")
@CrossOrigin("*")
public class StudyMaterialController {

    @Autowired
    private StudyMaterialRepository studyMaterialRepository;

    // ✅ UPLOAD MATERIAL (Teacher)
    @PostMapping("/upload")
    public ResponseEntity<?> uploadMaterial(
            @RequestParam("title") String title,
            @RequestParam("tag") String tag,
            @RequestParam("subject") String subject, // ✅ NEW
            @RequestParam("file") MultipartFile file
    ) {
        try {
            String uploadDir = System.getProperty("user.dir") + File.separator + "uploads";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            String filePath = uploadDir + File.separator + fileName;
            file.transferTo(new File(filePath));

            StudyMaterial material = new StudyMaterial();
            material.setTitle(title);
            material.setTag(tag);
            material.setSubject(subject); // ✅ NEW
            material.setFileName(fileName);
            material.setFilePath("/uploads/" + fileName);

            studyMaterialRepository.save(material);

            return ResponseEntity.ok("Material uploaded successfully");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Upload failed");
        }
    }

    // ✅ VIEW ALL MATERIALS
    @GetMapping
    public List<StudyMaterial> getAllMaterials() {
        return studyMaterialRepository.findAll();
    }

    // ✅ NEW: SUBJECT-WISE MATERIALS
    @GetMapping("/subject/{subject}")
    public List<StudyMaterial> getBySubject(@PathVariable String subject) {
   return studyMaterialRepository.findBySubjectIgnoreCase(subject);
    }
   @DeleteMapping("/delete/{id}")
public ResponseEntity<String> deleteMaterial(@PathVariable Long id){

    if(!studyMaterialRepository.existsById(id)){
        return ResponseEntity.badRequest().body("Material not found");
    }

    studyMaterialRepository.deleteById(id);
    return ResponseEntity.ok("Material Deleted Successfully");
}
}