package com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.application.service;

import com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.domain.model.dto.UserDto;
import com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.domain.service.UserDomainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserApplicationServiceImpl implements UserApplicationService {

    @Autowired
    UserDomainService userDomainService;

    @Override
    public UserDto create(UserDto userDto) throws Exception {
        return userDomainService.create(userDto);
    }

    @Override
    public UserDto edit(UserDto userDto) throws Exception {
        return userDomainService.edit(userDto);
    }

    @Override
    public void remove(Long id) throws Exception {
        userDomainService.remove(id);
    }

    @Override
    public UserDto findById(Long id) throws Exception {
        return userDomainService.findById(id);
    }

    @Override
    public List<UserDto> findAll() throws Exception {
        return userDomainService.findAll();
    }
}
