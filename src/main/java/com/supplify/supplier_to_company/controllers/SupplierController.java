package com.supplify.supplier_to_company.controllers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.supplify.supplier_to_company.dtos.SupplierRegistrationDto;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/s2c/api/v1/supplier")
public class SupplierController {

    @Autowired
    private ObjectMapper objectMapper = new ObjectMapper();

    @PostMapping("/start-registration")
    public ResponseEntity startRegistration(
            @RequestPart(value = "gstCertificate") MultipartFile gstCertificate,
            @RequestPart(value = "panCard") MultipartFile panCard,
            @RequestPart(value = "businessLicense") MultipartFile businessLicense,
            @RequestPart(value = "isoCertificate") MultipartFile isoCertificate,
            @RequestPart(value = "msmeCertificate") MultipartFile msmeCertificate,
            @RequestPart(value = "insurancePapers") MultipartFile insurancePapers,
            @RequestPart(value = "supplierInformation") String supplierInfo
            ) throws JsonProcessingException {

        SupplierRegistrationDto supplierRegistrationDto = objectMapper.readValue(supplierInfo, SupplierRegistrationDto.class);

    }
}
