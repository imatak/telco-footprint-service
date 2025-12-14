package com.example.telco.dto;

public record ServiceDTO(
        Long id,
        String service,
        Boolean value,
        String comment
) {}