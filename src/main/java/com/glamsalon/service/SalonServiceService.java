package com.glamsalon.service;

import com.glamsalon.dto.ServiceDto;
import com.glamsalon.entity.SalonService;
import com.glamsalon.repository.SalonServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SalonServiceService {

    @Autowired
    private SalonServiceRepository repository;

    public ServiceDto addService(ServiceDto dto) {
        SalonService s = new SalonService();
        s.setServiceName(dto.getServiceName());
        s.setCategory(dto.getCategory());
        s.setPrice(dto.getPrice());
        s.setDurationInMinutes(dto.getDurationInMinutes());
        s.setDescription(dto.getDescription());
        SalonService saved = repository.save(s);
        dto.setId(saved.getId());
        return dto;
    }

    public List<ServiceDto> getAllServices() {
        return repository.findAll().stream().map(s -> {
            ServiceDto d = new ServiceDto();
            d.setId(s.getId());
            d.setServiceName(s.getServiceName());
            d.setCategory(s.getCategory());
            d.setPrice(s.getPrice());
            d.setDurationInMinutes(s.getDurationInMinutes());
            d.setDescription(s.getDescription());
            return d;
        }).collect(Collectors.toList());
    }

    public void deleteService(Long id) {
        repository.deleteById(id);
    }
}