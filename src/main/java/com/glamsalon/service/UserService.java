package com.glamsalon.service;

import com.glamsalon.dto.UserDto;
import com.glamsalon.entity.User;
import com.glamsalon.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public UserDto register(UserDto dto) {
        User u = new User();
        u.setName(dto.getName());
        u.setEmail(dto.getEmail());
        u.setPassword(dto.getPassword());
        u.setPhone(dto.getPhone());
        User saved = repository.save(u);
        dto.setId(saved.getId());
        return dto;
    }

    public List<UserDto> getAllUsers() {
        return repository.findAll().stream().map(u -> {
            UserDto d = new UserDto();
            d.setId(u.getId());
            d.setName(u.getName());
            d.setEmail(u.getEmail());
            d.setPassword(u.getPassword());
            d.setPhone(u.getPhone());
            return d;
        }).collect(Collectors.toList());
    }
}