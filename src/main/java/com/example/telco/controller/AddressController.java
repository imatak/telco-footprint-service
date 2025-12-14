package com.example.telco.controller;

import com.example.telco.entity.Address;
import com.example.telco.service.AddressService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addresses")
public class AddressController {

    private final AddressService addressService;
    public AddressController(AddressService addressService) { this.addressService = addressService; }

    @GetMapping(produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public List<Address> getAll() { return addressService.getAll(); }

    @GetMapping(value="/{id}", produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public Address getById(@PathVariable Long id) { return addressService.getById(id); }

    @GetMapping(value="/search", produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public List<Address> searchByCity(@RequestParam String city) { return addressService.getByCity(city); }

    @PostMapping(consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public Address create(@Valid @RequestBody Address address) { return addressService.create(address); }

    @PutMapping(value="/{id}", consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public Address update(@PathVariable Long id, @Valid @RequestBody Address address) {
        return addressService.update(id, address);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { addressService.delete(id); }
}
