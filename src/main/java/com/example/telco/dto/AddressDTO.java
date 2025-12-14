package com.example.telco.dto;

import com.example.telco.entity.ServiceEntity;
import java.util.List;

public record AddressDTO(
        Long id,
        String streetNo,
        String street,
        String city,
        String post,
        Integer postNo,
        List<ServiceEntity> services
) {}
