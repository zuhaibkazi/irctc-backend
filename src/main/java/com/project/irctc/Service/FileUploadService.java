package com.project.irctc.Service;

import com.project.irctc.DTO.ImageMetaData;
import com.project.irctc.Helper.Helper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileUploadService {
    @Value("${file.uploads.folder}")
    private String folderName;

   public ImageMetaData uploadImageFile(@RequestParam("file") MultipartFile file) throws IOException {

        String originalFilename = file.getOriginalFilename();
        String fileNameWithPath=Helper.getFileName(folderName,originalFilename);
        if (!Files.exists(Paths.get(folderName))){
            Files.createDirectories(Paths.get(folderName));
        }
        Files.copy(file.getInputStream(), Paths.get(fileNameWithPath), StandardCopyOption.REPLACE_EXISTING);
        ImageMetaData imageMetaData= new ImageMetaData();
        imageMetaData.setFileId(UUID.randomUUID().toString());
        imageMetaData.setFileName(fileNameWithPath);
        imageMetaData.setFileSize(file.getSize());
        imageMetaData.setContentType(file.getContentType());
        return imageMetaData;
    }
}
