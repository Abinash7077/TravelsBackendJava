package net.smtravels.dto.Requests;

public class TravelFilterRequest {
    private String location;
    private Double minPrice;    // ✅ Add this field
    private Double maxPrice;    // ✅ Add this field
    private String sortBy;
    private String sortOrder;
    private boolean image;

    // Constructors
    public TravelFilterRequest() {}

    public TravelFilterRequest(String location, Double minPrice, Double maxPrice, String sortBy, String sortOrder) {
        this.location = location;
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.sortBy = sortBy;
        this.sortOrder = sortOrder;
    }

    // Getters and Setters
    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Double getMinPrice() {    // ✅ Add this getter
        return minPrice;
    }

    public void setMinPrice(Double minPrice) {    // ✅ Add this setter
        this.minPrice = minPrice;
    }

    public Double getMaxPrice() {    // ✅ Add this getter
        return maxPrice;
    }

    public void setMaxPrice(Double maxPrice) {    // ✅ Add this setter
        this.maxPrice = maxPrice;
    }

    public String getSortBy() {
        return sortBy;
    }

    public void setSortBy(String sortBy) {
        this.sortBy = sortBy;
    }

    public String getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
    }
}