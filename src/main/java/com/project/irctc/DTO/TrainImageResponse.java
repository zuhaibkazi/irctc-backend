package com.project.irctc.DTO;

import com.project.irctc.Entity.TrainImage;

import java.time.LocalDateTime;

public record TrainImageResponse(
        Long id,
        long size,
        String fileName,
        String fileType,
        String url,
        LocalDateTime uploadTime
) {

    public static TrainImageResponse from(TrainImage trainImage,String baseUrl){
        return  new TrainImageResponse(
                trainImage.getId(),
                trainImage.getSize(),
                trainImage.getFileName(),
                trainImage.getFileType(),
                baseUrl+"/"+trainImage.getFileName(),
                trainImage.getUploadTime()
        );
    }
}
