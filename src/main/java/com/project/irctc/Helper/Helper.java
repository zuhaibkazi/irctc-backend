package com.project.irctc.Helper;

import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

public class Helper {

    public static String getFileName(String folder,String originalFileName){
        return folder+UUID.randomUUID()+"_"+originalFileName;
    }

    /*
    Mumbai

Mumbai Central

Howrah Shalimar

New Delhi

Chennai Egmore

Bangalore City

Secunderabad Junction

Pune Lonavala
     */

}
