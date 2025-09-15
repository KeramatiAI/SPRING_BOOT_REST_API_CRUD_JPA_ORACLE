package com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.application.presentation.controller;

import com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.application.service.UserApplicationService;
import com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.domain.model.dto.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1", method = RequestMethod.GET)
public class UserController {

//    @GetMapping("/test")
//    @PostMapping()
//    @PutMapping()
//    @DeleteMapping()
//    @PatchMapping()

    @Autowired
    UserApplicationService userApplicationService;

//    @GetMapping("/test")
//    public ResponseEntity<?> test() throws Exception {
//        return new ResponseEntity<>("test is done.", HttpStatus.CREATED);
//    }

    @PostMapping("/users")
    public ResponseEntity<UserDto> create(@RequestBody UserDto userDto) throws Exception {
        userDto = userApplicationService.create(userDto);
        return new ResponseEntity<>(userDto, HttpStatus.CREATED);
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<UserDto> edit(@PathVariable Long id ,@RequestBody UserDto userDto) throws Exception {
        userDto.setId(id);
        userDto = userApplicationService.edit(userDto);
        return new ResponseEntity<>(userDto, HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<UserDto> remove(@PathVariable Long id) throws Exception {
        userApplicationService.remove(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) throws Exception {

        UserDto userDto = userApplicationService.findById(id);

        return new ResponseEntity<>(userDto, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> findAll() throws Exception {
        List<UserDto> userDtos = userApplicationService.findAll();
        return new ResponseEntity<>(userDtos, HttpStatus.OK);
    }
}
