package com.ecommerce.system.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "USER_MST")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private int id;

    @Column(name = "USER_NM")
    private String name;

    @Column(name = "EMAIL",unique = true)
    private String email;

    @Column(name = "ADDRESS",length = Integer.MAX_VALUE)
    private String address;

    @CreationTimestamp
    @Column(name = "CREATED_AT",updatable = false)
    private LocalDateTime createdAt;
}
