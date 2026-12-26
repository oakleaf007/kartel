package com.kartel.vendor.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.kartel.vendor.DTO.VendorRegisterRequest;
import com.kartel.vendor.entity.Vendor;
import com.kartel.vendor.enums.VendorStatus;
import com.kartel.vendor.exception.UserAlreadyExistsException;
import com.kartel.vendor.repository.VendorRepository;

@Service
public class VendorServiceImpl implements VendorService {
	 private final VendorRepository vendorRepository;

	    public VendorServiceImpl(VendorRepository vendorRepository) {
	        this.vendorRepository = vendorRepository;
	    }
	@Override
	public Vendor registerVendor(UUID userId, VendorRegisterRequest request) {
		// TODO Auto-generated method stub
		if(vendorRepository.existsByUserId(userId)) {
			throw new UserAlreadyExistsException("A vendor application already exists");
			
		}
		
		Vendor vendor = new Vendor(
					userId,
					request.getStoreName(),
					request.getBusinessDescription()
				
				);
		
		vendor.setStatus(VendorStatus.PENDING);
		
		return vendorRepository.save(vendor);
	}

}
