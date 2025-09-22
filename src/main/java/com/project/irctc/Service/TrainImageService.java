package com.project.irctc.Service;

import com.project.irctc.DTO.TrainImageResponse;
import com.project.irctc.Entity.Train;
import com.project.irctc.Entity.TrainImage;
import com.project.irctc.Exceptions.ResourceNotFound;
import com.project.irctc.Repos.TrainImageRepo;
import com.project.irctc.Repos.TrainRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;


@Service
public class TrainImageService {
    @Value("${file.uploads.folder}")
    private String folderPath;
    @Autowired
    private TrainRepo trainRepo;
    @Autowired
    private TrainImageRepo trainImageRepo;
    public TrainImageResponse uploadTrainImage(MultipartFile file,int trainId) throws IOException {

        Train train = trainRepo.findById(trainId).orElseThrow(() -> new ResourceNotFound("no train found"));
        if (Files.exists(Paths.get(folderPath))){
        System.out.println("creating folder");
        Files.createDirectories(Paths.get(folderPath));
    }
    String filePath = folderPath+ UUID.randomUUID()+"_"+file.getOriginalFilename();
    Files.copy(file.getInputStream(),Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);
        TrainImage trainImage = new TrainImage();
        trainImage.setFileName(filePath);
        trainImage.setSize(file.getSize());
        trainImage.setFileType(file.getContentType());
        trainImage.setTrain(train);
        train.setTrainImage(trainImage);
        TrainImage savedTrainImage = trainImageRepo.save(trainImage);
       return TrainImageResponse.from(savedTrainImage,"https://localhost:8080");
    }
}
