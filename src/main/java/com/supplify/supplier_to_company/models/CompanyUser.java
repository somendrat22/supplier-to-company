package com.supplify.supplier_to_company.models;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "company_users")
public class CompanyUser {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    UUID id;
    @ManyToOne
    Company company;
    String fullName;
    String email;
    Long phoneNumber;
    List<Role> roles;
    boolean isActive;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;

}
