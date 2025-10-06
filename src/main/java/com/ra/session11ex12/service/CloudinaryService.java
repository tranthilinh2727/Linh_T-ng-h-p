package com.ra.session11ex12.service;

import com.cloudinary.Cloudinary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class CloudinaryService {
@Autowired
Cloudinary cloudinary;
public String upload(MultipartFile file) {
    try{ Map uploadResult = cloudinary.uploader().upload(file.getBytes(),
            ObjectUtils.asMap("resource_type", "auto"));
        return uploadResult.get("secure_url").toString();}
    catch (IOException e){
        throw new RuntimeException("Upload failed",e);
    }
}
}
