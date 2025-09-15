package com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.domain.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "USERS")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    private String family;
    private String user_name;
    private String pass_word;
    private String email;
    private Date registration_date;
}
