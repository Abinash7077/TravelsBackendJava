package net.smtravels.services;

import net.smtravels.dto.Requests.TravelFilterRequest;
import net.smtravels.dto.responses.TravelResponse;

public abstract class TravelService {
    public abstract TravelResponse getTravelDetails(TravelFilterRequest filter);
}
