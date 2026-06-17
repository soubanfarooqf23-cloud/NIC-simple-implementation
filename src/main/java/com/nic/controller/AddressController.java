package com.nic.controller;

import com.nic.entity.Address;
import com.nic.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/applications/{trackingId}/address")
@RequiredArgsConstructor
public class AddressController {
    private final AddressService addressService;
    
    @PostMapping
    public void submitAddress(@PathVariable Long trackingId, @RequestBody Address address) {
        addressService.submitAddress(trackingId, address);
    }
    
    @GetMapping
    public Address getAddress(@PathVariable Long trackingId) {
        return addressService.getAddress(trackingId);
    }
}
