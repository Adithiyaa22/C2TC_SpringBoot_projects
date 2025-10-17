package com.tnsif.shopownerservice.service;

import java.util.List;
import java.util.Optional;

import com.tnsif.shopownerservice.entity.ShopOwner;

public interface ShopOwnerService {
    ShopOwner save(ShopOwner owner);
    List<ShopOwner> findAll();
    Optional<ShopOwner> findById(Long id);
    ShopOwner update(Long id, ShopOwner owner);
    void deleteById(Long id);
}