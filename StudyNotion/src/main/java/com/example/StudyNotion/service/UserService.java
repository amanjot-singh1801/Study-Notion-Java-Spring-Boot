package com.example.StudyNotion.service;

import com.example.StudyNotion.dto.UserDto;
import com.example.StudyNotion.entity.UserDetailsEntity;
import com.example.StudyNotion.repo.UserDetailsRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserDetailsRepository userDetailsRepository;

    public UserService(UserDetailsRepository userDetailsRepository) {
        this.userDetailsRepository = userDetailsRepository;
    }

    public UserDto saveUserService(UserDto userDto){

        // Convert DTO → Entity
        UserDetailsEntity entity = new UserDetailsEntity();
        entity.setName(userDto.getName());

        // Save entity
        UserDetailsEntity savedEntity = userDetailsRepository.save(entity);

        // Convert Entity → DTO
        UserDto responseDto = new UserDto();
        responseDto.setId(savedEntity.getId());
        responseDto.setName(savedEntity.getName());

        return responseDto;
    }
}