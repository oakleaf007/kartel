package com.kartel.vendor.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kartel.vendor.entity.Vendor;

public interface VendorRepository extends JpaRepository<Vendor, UUID>{

	Optional<Vendor> findByUserId(UUID userId);
	
	boolean existsByUserId(UUID userId);
	
}
