package com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.domain.repository;

import com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.domain.model.entity.User;

import java.util.List;


public interface UserRepository {

    public User create(User user) throws Exception;

    public User edit(User user) throws Exception;

    public void remove(User user) throws Exception;

    public User findById(Long id) throws Exception;

    public List<User> findAll() throws Exception;

}
