package com.mind.cloudvendor.service;

import com.mind.cloudvendor.entity.CloudVendor;
import com.mind.cloudvendor.repository.CloudVendorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CloudVendorServiceImpl implements CloudVendorService {

    @Autowired
    private CloudVendorRepository cloudVendorRepository;

    @Override
    public String createCloudVendor(CloudVendor cloudVendor) {
        validateCloudVendor(cloudVendor);
        if (cloudVendorRepository.existsById(cloudVendor.getVendorId())) {
            throw new IllegalArgumentException("Vendor already exists: " + cloudVendor.getVendorId());
        }
        cloudVendorRepository.save(cloudVendor);
        return "Cloud Vendor Created Successfully";
    }

    @Override
    public String updateCloudVendor(CloudVendor cloudVendor) {
        validateCloudVendor(cloudVendor);
        if (!cloudVendorRepository.existsById(cloudVendor.getVendorId())) {
            throw new RuntimeException("Vendor not found with id: " + cloudVendor.getVendorId());
        }
        cloudVendorRepository.save(cloudVendor);
        return "Cloud Vendor Updated Successfully";
    }

    @Override
    public String deleteCloudVendor(String vendorId) {
        if (!cloudVendorRepository.existsById(vendorId)) {
            throw new RuntimeException("Vendor not found with id: " + vendorId);
        }
        cloudVendorRepository.deleteById(vendorId);
        return "Cloud Vendor Deleted Successfully";
    }

    @Override
    public CloudVendor getCloudVendor(String vendorId) {
        return cloudVendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + vendorId));
    }

    @Override
    public List<CloudVendor> getAllCloudVendors() {
        return cloudVendorRepository.findAll();
    }

    private void validateCloudVendor(CloudVendor cloudVendor) {
        if (cloudVendor == null || cloudVendor.getVendorId() == null || cloudVendor.getVendorId().isBlank()) {
            throw new IllegalArgumentException("vendorId is required");
        }
        if (cloudVendor.getVendorName() == null || cloudVendor.getVendorName().isBlank()) {
            throw new IllegalArgumentException("vendorName is required");
        }
        if (cloudVendor.getVendorPhoneNumber() == null
            || !cloudVendor.getVendorPhoneNumber().matches("^[+]?[0-9]{10,15}$")) {
            throw new IllegalArgumentException("vendorPhoneNumber must contain 10 to 15 digits");
        }
    }
}
