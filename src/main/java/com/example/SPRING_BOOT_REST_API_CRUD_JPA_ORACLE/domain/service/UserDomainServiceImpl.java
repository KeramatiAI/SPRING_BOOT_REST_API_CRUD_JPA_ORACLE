package com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.domain.service;

import com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.domain.model.dto.UserDto;
import com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.domain.model.entity.User;
import com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.domain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserDomainServiceImpl implements UserDomainService {

    @Autowired
    UserRepository userRepository;


    @Override
    public UserDto create(UserDto userDto) throws Exception {
        User user = new User();

//        user.setId(userDto.getId());
        user.setName(userDto.getName());
        user.setFamily(userDto.getFamily());
        user.setUser_name(userDto.getUser_name());
        user.setPass_word(userDto.getPass_word());
        user.setEmail(userDto.getEmail());
        user.setRegistration_date(userDto.getRegistration_date());

        user = userRepository.create(user);

        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setFamily(user.getFamily());
        userDto.setUser_name(user.getUser_name());
        userDto.setPass_word(user.getPass_word());
        userDto.setEmail(user.getEmail());
        userDto.setRegistration_date(user.getRegistration_date());

        return userDto;
    }

    @Override
    public UserDto edit(UserDto userDto) throws Exception {
        User user = new User();

        user.setId(userDto.getId());
        user.setName(userDto.getName());
        user.setFamily(userDto.getFamily());
        user.setUser_name(userDto.getUser_name());
        user.setPass_word(userDto.getPass_word());
        user.setEmail(userDto.getEmail());
        user.setRegistration_date(userDto.getRegistration_date());

        user = userRepository.edit(user);

        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setFamily(user.getFamily());
        userDto.setUser_name(user.getUser_name());
        userDto.setPass_word(user.getPass_word());
        userDto.setEmail(user.getEmail());
        userDto.setRegistration_date(user.getRegistration_date());

        return userDto;
    }

    @Override
    public void remove(Long id) throws Exception {

        User user = userRepository.findById(id);

        userRepository.remove(user);
    }

    @Override
    public UserDto findById(Long id) throws Exception {
        UserDto userDto = null;

        User user = userRepository.findById(id);

        if (!(user == null)) {
            userDto = new UserDto();

            userDto.setId(user.getId());
            userDto.setName(user.getName());
            userDto.setFamily(user.getFamily());
            userDto.setUser_name(user.getUser_name());
            userDto.setPass_word(user.getPass_word());
            userDto.setEmail(user.getEmail());
            userDto.setRegistration_date(user.getRegistration_date());
        }


        return userDto;
    }

    @Override
    public List<UserDto> findAll() throws Exception {

        List<UserDto> userDtos = null;

        List<User> users = userRepository.findAll();

        if (!(users.isEmpty())) {
            userDtos = new ArrayList<>(users.size());

            for (User user : users) {
                UserDto userDto = new UserDto();
                userDto.setId(user.getId());
                userDto.setName(user.getName());
                userDto.setFamily(user.getFamily());
                userDto.setUser_name(user.getUser_name());
                userDto.setPass_word(user.getPass_word());
                userDto.setEmail(user.getEmail());
                userDto.setRegistration_date(user.getRegistration_date());

                userDtos.add(userDto);
            }
        }
        return userDtos;
    }
}
