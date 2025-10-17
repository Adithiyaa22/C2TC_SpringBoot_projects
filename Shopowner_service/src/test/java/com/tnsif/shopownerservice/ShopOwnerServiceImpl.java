package com.tnsif.shopownerservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.shopownerservice.entity.ShopOwner;
import com.tnsif.shopownerservice.repository.ShopOwnerRepository;

@Service
public class ShopOwnerServiceImpl implements ShopOwnerService {

    @Autowired
    private ShopOwnerRepository repository;

    @Override
    public ShopOwner save(ShopOwner owner) {
        return repository.save(owner);
    }

    @Override
    public List<ShopOwner> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<ShopOwner> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public ShopOwner update(Long id, ShopOwner ownerDetails) {
        ShopOwner existing = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("ShopOwner not found: " + id));
        
        existing.setOwnerName(ownerDetails.getOwnerName());
        existing.setEmail(ownerDetails.getEmail());
        existing.setPhoneNumber(ownerDetails.getPhoneNumber());
        existing.setShopName(ownerDetails.getShopName());
        existing.setAddress(ownerDetails.getAddress());
        existing.setLicenseNumber(ownerDetails.getLicenseNumber());

        return repository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}