package com.example.telco.controller;

import com.example.telco.entity.ServiceEntity;
import com.example.telco.service.ServiceService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServiceController {
    private final ServiceService serviceService;
    public ServiceController(ServiceService serviceService) { this.serviceService = serviceService; }

    @GetMapping(produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public List<ServiceEntity> getAll() { return serviceService.getAll(); }

    @GetMapping(value="/{id}", produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public ServiceEntity getById(@PathVariable Long id) { return serviceService.getById(id); }

    @PostMapping(consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public ServiceEntity create(@Valid @RequestBody ServiceEntity serviceEntity) { return serviceService.create(serviceEntity); }

    @PutMapping(value="/{id}", consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public ServiceEntity update(@PathVariable Long id, @Valid @RequestBody ServiceEntity service) {
        return serviceService.update(id, service);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { serviceService.delete(id); }
}
