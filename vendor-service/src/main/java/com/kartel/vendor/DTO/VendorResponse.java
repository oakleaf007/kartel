package com.kartel.vendor.DTO;

import java.time.Instant;
import java.util.UUID;

import com.kartel.vendor.enums.VendorStatus;

public class VendorResponse {

    private UUID id;
    private String storeName;
    private String businessDescription;
    private VendorStatus status;
    private Instant createdAt;

    public VendorResponse(UUID id, String storeName,
                          String businessDescription,
                          VendorStatus status, Instant createdAt) {
        this.id = id;
        this.storeName = storeName;
        this.businessDescription = businessDescription;
        this.status = status;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public String getStoreName() {
        return storeName;
    }

    public String getBusinessDescription() {
        return businessDescription;
    }

    public VendorStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}