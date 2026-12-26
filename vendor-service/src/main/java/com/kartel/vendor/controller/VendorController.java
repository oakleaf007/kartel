package com.kartel.vendor.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kartel.vendor.DTO.VendorRegisterRequest;
import com.kartel.vendor.DTO.VendorResponse;
import com.kartel.vendor.entity.Vendor;
import com.kartel.vendor.service.VendorService;

@RestController
@RequestMapping("/api/v1/vendors")
public class VendorController {
	
	private final VendorService vendorService;

	public VendorController(VendorService vendorService) {
		super();
		this.vendorService = vendorService;
	}

	@PostMapping("/register")
	public ResponseEntity<?> registerVendor(
			@AuthenticationPrincipal Jwt jwt,
			@RequestBody VendorRegisterRequest request
			){
		UUID userId = UUID.fromString(jwt.getSubject());
		Vendor vendor = vendorService.registerVendor(userId, request);
		
		
		VendorResponse response = new VendorResponse(
				vendor.getId(),
				vendor.getStoreName(),
				vendor.getBusinessDescription(),
				vendor.getStatus(),
				vendor.getCreatedAt()
				);
		
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body(response);
	}
	
}
