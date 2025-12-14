package com.example.telco.service;

import com.example.telco.entity.ServiceEntity;
import com.example.telco.exception.ResourceNotFoundException;
import com.example.telco.repository.ServiceRepository;

import java.util.List;

@org.springframework.stereotype.Service
public class ServiceService {
    private final ServiceRepository repository;

    public ServiceService(ServiceRepository repository) { this.repository = repository; }

    public List<ServiceEntity> getAll() { return repository.findAll(); }

    public ServiceEntity getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found"));
    }

    public ServiceEntity create(ServiceEntity service) { return repository.save(service); }

    public ServiceEntity update(Long id, ServiceEntity serviceDetails) {
        ServiceEntity service = getById(id);
        service.setService(serviceDetails.getService());
        service.setValue(serviceDetails.getValue());
        service.setComment(serviceDetails.getComment());
        return repository.save(service);
    }

    public void delete(Long id) { repository.deleteById(id); }
}
