package com.knowvia.knowvia.service;

import java.io.File;
import java.io.IOException;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.knowvia.knowvia.entity.StudyMaterial;
import com.knowvia.knowvia.repository.StudyMaterialRepository;

@Service
public class StudyMaterialService {

    private final StudyMaterialRepository repo;

    private static final String UPLOAD_DIR = "uploads/";

    public StudyMaterialService(StudyMaterialRepository repo) {
        this.repo = repo;
    }

    public StudyMaterial uploadMaterial(
            String title,
            String tag,
            MultipartFile file
    ) throws IOException {

        // create folder if not exists
        File dir = new File(UPLOAD_DIR);
        if (!dir.exists()) dir.mkdirs();

        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        String path = UPLOAD_DIR + fileName;

        file.transferTo(new File(path));

        StudyMaterial material = new StudyMaterial();
        material.setTitle(title);
        material.setTag(tag);
        material.setFileName(fileName);
        material.setFilePath(path);

        return repo.save(material);
    }
}