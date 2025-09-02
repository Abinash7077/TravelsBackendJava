package net.smtravels.controllers;

import com.cloudinary.Cloudinary;
import net.smtravels.dto.Requests.TravelFilterRequest;  // ✅ Correct import path
import net.smtravels.dto.Requests.UploadData;
import net.smtravels.dto.responses.TravelResponse;      // ✅ Correct import path
import net.smtravels.models.UploadModel;
import net.smtravels.services.TravelService;            // ✅ Make sure this path is correct
import net.smtravels.services.UploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/travel")
public class TravelController {
private Cloudinary cloudinary;
    private final TravelService travelService;
    private final UploadService uploadService;

    @Autowired

    // ✅ Manual constructor injection
    public TravelController(TravelService travelService,UploadService uploadService) {
        this.travelService = travelService;
        this.uploadService = uploadService;
    }


    // ✅ Simple test endpoint
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Travel API is running!");
    }

    @PostMapping("/getTravelDetails")
    public ResponseEntity<TravelResponse> getTravelDetails(@RequestBody TravelFilterRequest filter) {
        try {
            TravelResponse response = travelService.getTravelDetails(filter);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            // ✅ Log the actual error
            System.err.println("Error in getTravelDetails: " + e.getMessage());
            e.printStackTrace();
            throw e; // Re-throw to see full stack trace
        }
    }

    // ✅ Add GET endpoint for testing
    @GetMapping("/getTravelDetails")
    public ResponseEntity<TravelResponse> getTravelDetailsGet(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) String sortOrder) {

        TravelFilterRequest filter = new TravelFilterRequest();
        filter.setLocation(location);
        filter.setSortBy(sortBy);
        filter.setSortOrder(sortOrder);

        TravelResponse response = travelService.getTravelDetails(filter);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/upload-products")
    public ResponseEntity<String> uploadTravelDetails(
            @RequestPart("data") UploadData data,
            @RequestPart(value = "image", required = false) MultipartFile image) {

        try {
            String result = uploadService.uploadTravelDetails(data, image);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Upload failed: " + e.getMessage());
        }
    }
}
