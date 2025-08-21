package net.smtravels.controllers;

import net.smtravels.dto.Requests.TravelFilterRequest;  // ✅ Correct import path
import net.smtravels.dto.responses.TravelResponse;      // ✅ Correct import path
import net.smtravels.services.TravelService;            // ✅ Make sure this path is correct
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/travel")
public class TravelController {

    private final TravelService travelService;

    // ✅ Manual constructor injection
    public TravelController(TravelService travelService) {
        this.travelService = travelService;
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
}