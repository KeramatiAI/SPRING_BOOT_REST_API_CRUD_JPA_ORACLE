package com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.domain.model.dto;

import lombok.Data;

import java.util.Date;

@Data
public class UserDto {

    private Long id;
    private String name;
    private String family;
    private String user_name;
    private String pass_word;
    private String email;
    private Date registration_date;
}
