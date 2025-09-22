package com.project.irctc.Controllers.Admin;

import com.project.irctc.DTO.*;
import com.project.irctc.Service.FileUploadService;
import com.project.irctc.Service.TrainImageService;
import com.project.irctc.Service.Implementations.TrainServiceImplementation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/trains/admin")
public class TrainControllerAdmin {

    @Autowired
    TrainServiceImplementation trainServiceImplementation;

    @Autowired
    TrainImageService trainImageService;
    @Autowired
    FileUploadService fileUploadService;
    @PostMapping("/photo")
    public TrainImageResponse uploadTrainFiles(
            @RequestParam("image") MultipartFile file,
            @PathVariable int trainId

            ) throws IOException {

       return trainImageService.uploadTrainImage(file,trainId);

    }

    @PostMapping("/create")
    public ResponseEntity<Void> add (@Valid @RequestBody TrainDTO trainDTO)  {

        trainServiceImplementation.addTrain(trainDTO);
        return new ResponseEntity<>(HttpStatus.OK);
 }

    @GetMapping("/all")
    public ResponseEntity<PagedResponse<TrainDTO>> getAll(
            @RequestParam(value = "size",defaultValue = "10") int size,
            @RequestParam(value = "page",defaultValue = "0") int page,
            @RequestParam(value = "sortBy",defaultValue = "name") String sortBy,
            @RequestParam(value = "sortDir",defaultValue = "asc") String sortDir
    )
    {

       return new ResponseEntity<> (trainServiceImplementation.getAll(size,page,sortBy,sortDir),HttpStatus.OK);

    }

    @GetMapping("/all/id/{id}")
    public ResponseEntity<TrainDTO> getOne(@PathVariable int id){
        return new ResponseEntity<>(trainServiceImplementation.getById(id),HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable int id){

        trainServiceImplementation.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<TrainDTO> updateById(@PathVariable int id,@RequestBody TrainDTO trainDTO){
       return new ResponseEntity<> (trainServiceImplementation.updateTrain(trainDTO,id),HttpStatus.OK);

    }


}
