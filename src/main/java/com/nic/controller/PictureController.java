package com.nic.controller;

import com.nic.entity.Picture;
import com.nic.service.PictureService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

@RestController
@RequestMapping("/api/applications/{trackingId}/picture")
@RequiredArgsConstructor
public class PictureController {
    private final PictureService pictureService;
    
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public void uploadPicture(@PathVariable Long trackingId, @RequestParam("file") MultipartFile file) throws IOException {
        pictureService.uploadPicture(trackingId, file.getBytes());
    }
    
    @GetMapping
    public Picture getPicture(@PathVariable Long trackingId) {
        return pictureService.getPicture(trackingId);
    }
}
