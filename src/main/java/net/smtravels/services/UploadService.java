package net.smtravels.services;

import net.smtravels.dto.Requests.UploadData;
import org.springframework.web.multipart.MultipartFile;

public interface UploadService {
    String uploadTravelDetails(UploadData dto, MultipartFile image);
}