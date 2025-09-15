package com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.application.service;

import com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.domain.model.dto.UserDto;

import java.util.List;

public interface UserApplicationService {
    public UserDto create(UserDto userDto) throws Exception;

    public UserDto edit(UserDto userDto) throws Exception;

    public void remove(Long id) throws Exception;

    public UserDto findById(Long id) throws Exception;

    public List<UserDto> findAll() throws Exception;
}
