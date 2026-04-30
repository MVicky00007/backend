package com.dendouser.service;

import com.dendouser.exception.ResourceNotFoundException;
import com.dendouser.model.Address;
import com.dendouser.repository.AddressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;

    public List<Address> getAll(String userId) {
        return addressRepository.findByUserId(userId);
    }

    public Address create(String userId, Address address) {
        address.setUserId(userId);
        return addressRepository.save(address);
    }

    public Address update(String userId, String addressId, Address updatedAddress) {
        Address existing = addressRepository.findByIdAndUserId(addressId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Address", "id", addressId));

        if (updatedAddress.getType() != null) existing.setType(updatedAddress.getType());
        if (updatedAddress.getLabel() != null) existing.setLabel(updatedAddress.getLabel());
        if (updatedAddress.getFullAddress() != null) existing.setFullAddress(updatedAddress.getFullAddress());
        if (updatedAddress.getLandmark() != null) existing.setLandmark(updatedAddress.getLandmark());
        if (updatedAddress.getLat() != null) existing.setLat(updatedAddress.getLat());
        if (updatedAddress.getLng() != null) existing.setLng(updatedAddress.getLng());

        return addressRepository.save(existing);
    }

    public void delete(String userId, String addressId) {
        Address address = addressRepository.findByIdAndUserId(addressId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Address", "id", addressId));
        addressRepository.delete(address);
    }
}
