package net.smtravels.services;

import net.smtravels.dto.Requests.TravelFilterRequest;
import net.smtravels.dto.Requests.UploadData;
import net.smtravels.dto.responses.TravelResponse;
import org.springframework.web.multipart.MultipartFile;


public interface TravelService {
    public  TravelResponse getTravelDetails(TravelFilterRequest filter);
}

