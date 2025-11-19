package com.supplify.supplier_to_company.services;

import com.supplify.supplier_to_company.dtos.SupplierRegistrationDto;
import com.supplify.supplier_to_company.exceptions.UploadFileException;
import com.supplify.supplier_to_company.models.Supplier;
import com.supplify.supplier_to_company.models.SupplierDocument;
import com.supplify.supplier_to_company.repositories.SupplierRepository;
import com.supplify.supplier_to_company.utilities.MappingUtilities;
import io.imagekit.sdk.models.results.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class SupplierService {

    @Autowired
    DocumentService documentService;

    @Autowired
    MappingUtilities mappingUtilities;

    @Autowired
    SupplierRepository supplierRepository;

    public void registerSupplier(
            MultipartFile gstCertificate,
            MultipartFile panCard,
            MultipartFile businessLicense,
            MultipartFile isoCertificate,
            MultipartFile msmeCertificate,
            MultipartFile insurancePapers,
            SupplierRegistrationDto supplierRegistrationDto
    ){
        Supplier supplier = mappingUtilities.mapToSupplier(supplierRegistrationDto);
        supplier = saveSupplier(supplier);
        SupplierDocument gstCertificate = documentService.uploadSupplierDocument(
                supplier,
                "gstCertificate",

                )


    }

    public Supplier saveSupplier(Supplier supplier){
        return supplierRepository.save(supplier);
    }




}
