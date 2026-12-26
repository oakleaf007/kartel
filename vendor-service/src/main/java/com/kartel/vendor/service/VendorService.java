package com.kartel.vendor.service;

import java.util.UUID;

import com.kartel.vendor.DTO.VendorRegisterRequest;
import com.kartel.vendor.entity.Vendor;

public interface VendorService {
	public Vendor registerVendor(UUID userId, VendorRegisterRequest request);
}
