package com.tnsif.shopownerservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tnsif.shopownerservice.entity.ShopOwner;
import com.tnsif.shopownerservice.service.ShopOwnerService;

@RestController
@RequestMapping("/api/shopowners")
public class ShopOwnerController {

    @Autowired
    private ShopOwnerService service;

    @PostMapping
    public ResponseEntity<ShopOwner> create(@RequestBody ShopOwner owner) {
        return ResponseEntity.ok(service.save(owner));
    }

    @GetMapping
    public ResponseEntity<List<ShopOwner>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShopOwner> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ShopOwner> update(@PathVariable Long id, @RequestBody ShopOwner owner) {
        return ResponseEntity.ok(service.update(id, owner));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}