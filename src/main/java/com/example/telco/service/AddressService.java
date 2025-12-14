package com.example.telco.service;

import com.example.telco.entity.Address;
import com.example.telco.exception.ResourceNotFoundException;
import com.example.telco.repository.AddressRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AddressService {
    private final AddressRepository addressRepository;

    public AddressService(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    public List<Address> getAll() { return addressRepository.findAll(); }

    public Address getById(Long id) {
        return addressRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Address not found"));
    }

    public List<Address> getByCity(String city) { return addressRepository.findByCityContainingIgnoreCase(city); }

    public Address create(Address address) { return addressRepository.save(address); }

    public Address update(Long id, Address addressDetails) {
        Address address = getById(id);
        address.setStreet(addressDetails.getStreet());
        address.setStreetNo(addressDetails.getStreetNo());
        address.setCity(addressDetails.getCity());
        address.setPost(addressDetails.getPost());
        address.setPostNo(addressDetails.getPostNo());
        return addressRepository.save(address);
    }

    public void delete(Long id) { addressRepository.deleteById(id); }
}
