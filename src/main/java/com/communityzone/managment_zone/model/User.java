package com.communityzone.managment_zone.model;

import java.util.UUID;

import org.w3c.dom.DocumentType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    // @Enumerated(EnumType.STRING)
    // private DocumentType documentType;
    // private String document;
    private String nomber;
    private String email;
    // private String cellPhone;
    private String password;
    // private Boolean Account_status;
    private String rol;
    
}
