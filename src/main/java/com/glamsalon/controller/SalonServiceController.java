package com.glamsalon.controller;

import com.glamsalon.dto.ServiceDto;
import com.glamsalon.service.SalonServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/services")
@CrossOrigin(origins = "*")
public class SalonServiceController {

    @Autowired
    private SalonServiceService service;

    @PostMapping
    public ServiceDto addService(@RequestBody ServiceDto dto) {
        return service.addService(dto);
    }

    @GetMapping
    public List<ServiceDto> getAllServices() {
        return service.getAllServices();
    }

    @DeleteMapping("/{id}")
    public String deleteService(@PathVariable Long id) {
        service.deleteService(id);
        return "Service Deleted";
    }
}