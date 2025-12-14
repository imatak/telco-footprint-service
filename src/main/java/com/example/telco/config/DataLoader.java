package com.example.telco.config;

import com.example.telco.entity.Address;
import com.example.telco.entity.ServiceEntity;
import com.example.telco.repository.AddressRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.ClassPathResource;

import java.util.ArrayList;
import java.util.List;

@Profile("!test")
@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(AddressRepository addressRepository) {
        return args -> {
            if (addressRepository.count() > 0) {
                return; // avoid duplicate inserts
            }

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(
                    new ClassPathResource("data.json").getInputStream()
            );

            for (JsonNode node : root) {
                JsonNode addrNode = node.get("address");

                Address address = new Address();
                address.setStreetNo(addrNode.get("streetNo").asText());
                address.setStreet(addrNode.get("street").asText());
                address.setCity(addrNode.get("city").asText());
                address.setPost(addrNode.get("post").asText());
                address.setPostNo(addrNode.get("postNo").asInt());

                List<ServiceEntity> services = new ArrayList<>();
                for (JsonNode svcNode : node.get("services")) {
                    ServiceEntity service = new ServiceEntity();
                    service.setService(svcNode.get("service").asText());
                    service.setValue(svcNode.get("value").asBoolean());
                    service.setComment(svcNode.get("comment").asText());
                    service.setAddress(address);
                    services.add(service);
                }

                address.setServices(services);
                addressRepository.save(address);
            }
        };
    }
}
